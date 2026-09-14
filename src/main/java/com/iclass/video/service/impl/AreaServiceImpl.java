package com.iclass.video.service.impl;

import com.iclass.video.dto.request.area.CreateAreaDTO;
import com.iclass.video.dto.request.area.UpdateAreaDTO;
import com.iclass.video.dto.response.advertisement.AdvertisementSimpleDTO;
import com.iclass.video.dto.response.area.AreaDetailDTO;
import com.iclass.video.dto.response.area.AreaResponseDTO;
import com.iclass.video.entity.*;
import com.iclass.video.exception.DuplicateEntityException;
import com.iclass.video.exception.ResourceNotFoundException;
import com.iclass.video.exception.UnauthorizedException;
import com.iclass.video.mapper.AdvertisementMapper;
import com.iclass.video.mapper.AreaMapper;
import com.iclass.video.repository.*;
import com.iclass.video.security.SecurityUtils;
import com.iclass.video.service.AreaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AreaServiceImpl implements AreaService {
    private final AreaRepository areaRepository;
    private final BranchRepository branchRepository;
    private final AreaVideoRepository areaVideoRepository;
    private final DeviceAreaRepository deviceAreaRepository;
    private final AreaMapper areaMapper;
    private final AreaAdvertisementRepository areaAdvertisementRepository;
    private final AdvertisementMapper advertisementMapper;
    private final SecurityUtils securityUtils;

    private void assertCompanyAccess(Area area) {
        Integer scopedCompanyId = securityUtils.getScopedCompanyId();
        if (scopedCompanyId != null && !area.getBranch().getCompany().getId().equals(scopedCompanyId)) {
            throw new UnauthorizedException("No tiene acceso a esta área");
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<AreaResponseDTO> findAll() {
        Integer scopedCompanyId = securityUtils.getScopedCompanyId();
        List<Area> areas = scopedCompanyId != null
                ? areaRepository.findByBranch_Company_Id(scopedCompanyId)
                : areaRepository.findAll();
        return areaMapper.toResponseDTOList(areas);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AreaResponseDTO> findByBranchId(Integer branchId) {
        if (!branchRepository.existsById(branchId)) {
            throw new ResourceNotFoundException("Sucursal", branchId);
        }
        Integer scopedCompanyId = securityUtils.getScopedCompanyId();
        if (scopedCompanyId != null && !branchRepository.existsByIdAndCompany_Id(branchId, scopedCompanyId)) {
            throw new UnauthorizedException("No tiene acceso a esta sucursal");
        }
        List<Area> areas = areaRepository.findByBranchId(branchId);
        return areaMapper.toResponseDTOList(areas);
    }

    @Override
    @Transactional(readOnly = true)
    public AreaResponseDTO findById(Integer id) {
        Area area = areaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Area", id));
        assertCompanyAccess(area);
        return areaMapper.toResponseDTO(area);
    }

    @Override
    @Transactional
    public AreaResponseDTO create(CreateAreaDTO dto) {
        if (areaRepository.existsByNameIgnoreCaseAndBranchId(dto.getName(), dto.getBranchId())) {
            throw new DuplicateEntityException("Area", "nombre", dto.getName());
        }

        Branch branch = branchRepository.findById(dto.getBranchId())
                .orElseThrow(() -> new ResourceNotFoundException("Sucursal", dto.getBranchId()));

        Integer scopedCompanyId = securityUtils.getScopedCompanyId();
        if (scopedCompanyId != null && !branch.getCompany().getId().equals(scopedCompanyId)) {
            throw new UnauthorizedException("No tiene acceso a esta sucursal");
        }

        Area area = areaMapper.toEntity(dto, branch);
        Area savedArea = areaRepository.save(area);
        return areaMapper.toResponseDTO(savedArea);
    }

    @Override
    @Transactional
    public AreaResponseDTO update(Integer id, UpdateAreaDTO dto) {
        Area area = areaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Area", id));
        assertCompanyAccess(area);

        if (dto.getName() != null && !dto.getName().equals(area.getName())) {
            if (areaRepository.existsByNameIgnoreCaseAndBranchId(dto.getName(), area.getBranch().getId())) {
                throw new DuplicateEntityException("Area", "nombre", id);
            }
        }

        areaMapper.updateEntity(area, dto);
        Area updatedArea = areaRepository.save(area);
        return areaMapper.toResponseDTO(updatedArea);
    }

    @Override
    @Transactional(readOnly = true)
    public AreaDetailDTO detail(Integer id) {
        Area area = areaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Area", id));
        assertCompanyAccess(area);

        List<AreaVideo> areaVideos = areaVideoRepository.findByAreaWithVideos(id);
        List<DeviceArea> currentDevices = deviceAreaRepository.findCurrentByAreaId(id);
        List<AreaAdvertisement> areaAdvertisements = areaAdvertisementRepository.findByAreaWithAdvertisements(id);
        List<AdvertisementSimpleDTO> advertisements = advertisementMapper.toSimpleDTOList(areaAdvertisements);

        return areaMapper.toDetailDTO(area, areaVideos, currentDevices, advertisements);
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        Area area = areaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Area", id));
        assertCompanyAccess(area);
        areaRepository.delete(area);
    }

    @Override
    @Transactional
    public void activate(Integer id) {
        Area area = areaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Area", id));
        assertCompanyAccess(area);
        area.setIsActive(true);
        areaRepository.save(area);
    }

    @Override
    @Transactional
    public void deactivate(Integer id) {
        Area area = areaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Area", id));
        assertCompanyAccess(area);
        area.setIsActive(false);
        areaRepository.save(area);
    }
}