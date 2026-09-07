package com.iclass.video.service.impl;

import com.iclass.video.dto.request.areaadvertisement.CreateAreaAdvertisementDTO;
import com.iclass.video.dto.request.areaadvertisement.SyncAreaAdvertisementDTO;
import com.iclass.video.dto.request.areaadvertisement.UpdateAreaAdvertisementDTO;
import com.iclass.video.dto.response.areaadvertisement.AreaAdvertisementResponseDTO;
import com.iclass.video.entity.Advertisement;
import com.iclass.video.entity.Area;
import com.iclass.video.entity.AreaAdvertisement;
import com.iclass.video.event.AdvertisementChangedEvent;
import com.iclass.video.exception.BadRequestException;
import com.iclass.video.exception.DuplicateEntityException;
import com.iclass.video.exception.ResourceNotFoundException;
import com.iclass.video.mapper.AreaAdvertisementMapper;
import com.iclass.video.repository.AdvertisementRepository;
import com.iclass.video.repository.AreaAdvertisementRepository;
import com.iclass.video.repository.AreaRepository;
import com.iclass.video.repository.BranchRepository;
import com.iclass.video.service.AreaAdvertisementService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class AreaAdvertisementServiceImpl implements AreaAdvertisementService {
    private final AreaAdvertisementRepository areaAdvertisementRepository;
    private final AdvertisementRepository advertisementRepository;
    private final AreaRepository areaRepository;
    private final BranchRepository branchRepository;
    private final AreaAdvertisementMapper areaAdvertisementMapper;
    private final ApplicationEventPublisher eventPublisher;

    @Override
    @Transactional(readOnly = true)
    public List<AreaAdvertisementResponseDTO> findByArea(Integer areaId) {
        if (!areaRepository.existsById(areaId)) {
            throw new ResourceNotFoundException("Área", areaId);
        }

        List<AreaAdvertisement> areaAdvertisements = areaAdvertisementRepository.findByAreaWithAdvertisements(areaId);
        return areaAdvertisementMapper.toResponseDTOList(areaAdvertisements);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AreaAdvertisementResponseDTO> findByBranch(Integer branchId) {
        if (!branchRepository.existsById(branchId)) {
            throw new ResourceNotFoundException("Sucursal", branchId);
        }

        List<AreaAdvertisement> areaAdvertisements = areaAdvertisementRepository.findCurrentByBranchId(branchId);
        return areaAdvertisementMapper.toResponseDTOList(areaAdvertisements);
    }

    @Override
    @Transactional
    public AreaAdvertisementResponseDTO create(CreateAreaAdvertisementDTO dto, Integer userId) {
        Advertisement advertisement = advertisementRepository.findById(dto.getAdvertisementId())
                .orElseThrow(() -> new ResourceNotFoundException("Anuncio", dto.getAdvertisementId()));

        Area area = areaRepository.findById(dto.getAreaId())
                .orElseThrow(() -> new ResourceNotFoundException("Área", dto.getAreaId()));

        if (!Boolean.TRUE.equals(advertisement.getIsActive())) {
            throw new BadRequestException("No se puede asignar un anuncio desactivado");
        }

        Integer advertisementCompanyId = advertisement.getCompany().getId();
        Integer areaCompanyId = area.getBranch().getCompany().getId();

        if (!advertisementCompanyId.equals(areaCompanyId)) {
            throw new BadRequestException("El anuncio y el área deben pertenecer a la misma empresa");
        }

        if (areaAdvertisementRepository.existsByAdvertisement_IdAndArea_Id(dto.getAdvertisementId(), dto.getAreaId())) {
            throw new DuplicateEntityException("El anuncio ya está asignado a esta área");
        }

        AreaAdvertisement areaAdvertisement = areaAdvertisementMapper.toEntity(
                advertisement,
                area,
                dto.getStartDate(),
                dto.getEndDate(),
                dto.getOrden()
        );
        AreaAdvertisement saved = areaAdvertisementRepository.save(areaAdvertisement);

        log.info("Anuncio id={} asignado a área id={}", dto.getAdvertisementId(), dto.getAreaId());
        eventPublisher.publishEvent(new AdvertisementChangedEvent(dto.getAreaId(), userId));

        return areaAdvertisementMapper.toResponseDTO(saved);
    }

    @Override
    @Transactional
    public AreaAdvertisementResponseDTO updateAssignment(Integer id, UpdateAreaAdvertisementDTO dto, Integer userId) {
        AreaAdvertisement areaAdvertisement = areaAdvertisementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("AreaAdvertisement", id));

        if (dto.getStartDate() != null) areaAdvertisement.setStartDate(dto.getStartDate());
        if (dto.getEndDate() != null) areaAdvertisement.setEndDate(dto.getEndDate());
        if (dto.getOrden() != null) areaAdvertisement.setOrden(dto.getOrden());

        areaAdvertisementRepository.save(areaAdvertisement);

        Integer areaId = areaAdvertisement.getArea().getId();
        eventPublisher.publishEvent(new AdvertisementChangedEvent(areaId, userId));
        log.info("AdvertisementChangedEvent publicado para área {}", areaId);

        return areaAdvertisementMapper.toResponseDTO(areaAdvertisement);
    }

    @Override
    @Transactional
    public void syncArea(Integer areaId, SyncAreaAdvertisementDTO dto, Integer userId) {
        Area area = areaRepository.findById(areaId)
                .orElseThrow(() -> new ResourceNotFoundException("Área", areaId));

        Integer areaCompanyId = area.getBranch().getCompany().getId();

        List<Integer> advertisementIds = dto.getAdvertisements().stream()
                .map(SyncAreaAdvertisementDTO.AdvertisementAssigment::getAdvertisementId)
                .collect(Collectors.toList());

        List<Advertisement> advertisements = advertisementRepository.findAllById(advertisementIds);

        if (advertisements.size() != advertisementIds.size()) {
            throw new BadRequestException("Algunos anuncios no existen");
        }

        for (Advertisement advertisement : advertisements) {
            if (!advertisement.getCompany().getId().equals(areaCompanyId)) {
                throw new BadRequestException(
                        "El anuncio '" + advertisement.getTitle() + "' no pertenece a la empresa del área"
                );
            }

            if (!Boolean.TRUE.equals(advertisement.getIsActive())) {
                throw new BadRequestException(
                        "El anuncio '" + advertisement.getTitle() + "' está desactivado y no puede asignarse"
                );
            }
        }

        areaAdvertisementRepository.deleteByAreaId(areaId);

        List<AreaAdvertisement> toSave = new ArrayList<>();
        for (SyncAreaAdvertisementDTO.AdvertisementAssigment item : dto.getAdvertisements()) {
            Advertisement advertisement = advertisements.stream()
                    .filter(a -> a.getId().equals(item.getAdvertisementId()))
                    .findFirst()
                    .orElseThrow();

            toSave.add(areaAdvertisementMapper.toEntity(
                    advertisement,
                    area,
                    item.getStartDate(),
                    item.getEndDate(),
                    item.getOrden()
            ));
        }

        areaAdvertisementRepository.saveAll(toSave);

        log.info("Anuncios sincronizados para área id={}: {} anuncios", areaId, dto.getAdvertisements().size());
        eventPublisher.publishEvent(new AdvertisementChangedEvent(areaId, userId));
    }

    @Override
    @Transactional
    public void delete(Integer id, Integer userId) {
        AreaAdvertisement areaAdvertisement = areaAdvertisementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("AreaAdvertisement", id));

        Integer areaId = areaAdvertisement.getArea().getId();

        areaAdvertisementRepository.delete(areaAdvertisement);
        log.info("AreaAdvertisement eliminado: id={}, areaId={}", id, areaId);

        eventPublisher.publishEvent(new AdvertisementChangedEvent(areaId, userId));
    }
}
