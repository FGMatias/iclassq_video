package com.iclass.video.service.impl;

import com.iclass.video.dto.request.advertisement.CreateAdvertisementDTO;
import com.iclass.video.dto.request.advertisement.UpdateAdvertisementDTO;
import com.iclass.video.dto.response.advertisement.AdvertisementResponseDTO;
import com.iclass.video.entity.Advertisement;
import com.iclass.video.entity.Company;
import com.iclass.video.exception.ResourceNotFoundException;
import com.iclass.video.mapper.AdvertisementMapper;
import com.iclass.video.repository.AdvertisementRepository;
import com.iclass.video.repository.CompanyRepository;
import com.iclass.video.service.AdvertisementService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdvertisementServiceImpl implements AdvertisementService {
    private final AdvertisementRepository advertisementRepository;
    private final CompanyRepository companyRepository;
    private final AdvertisementMapper advertisementMapper;

    @Override
    @Transactional(readOnly = true)
    public List<AdvertisementResponseDTO> findAll() {
        List<Advertisement> advertisements = advertisementRepository.findAll();
        return advertisementMapper.toResponseDTOList(advertisements);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AdvertisementResponseDTO> findByCompany(Integer companyId) {
        List<Advertisement> advertisements = advertisementRepository.findByCompany_Id(companyId);
        return advertisementMapper.toResponseDTOList(advertisements);
    }

    @Override
    @Transactional(readOnly = true)
    public AdvertisementResponseDTO findById(Integer id) {
        Advertisement advertisement = advertisementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Anuncio", id));
        return advertisementMapper.toResponseDTO(advertisement);
    }

    @Override
    @Transactional
    public AdvertisementResponseDTO create(CreateAdvertisementDTO dto) {
        Company company = companyRepository.findById(dto.getCompanyId())
                .orElseThrow(() -> new ResourceNotFoundException("Empresa", dto.getCompanyId()));

        Advertisement advertisement = advertisementMapper.toEntity(dto, company);
        Advertisement savedAdvertisement = advertisementRepository.save(advertisement);
        return advertisementMapper.toResponseDTO(savedAdvertisement);
    }

    @Override
    @Transactional
    public AdvertisementResponseDTO update(Integer id, UpdateAdvertisementDTO dto) {
        Advertisement advertisement = advertisementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Anuncio", id));

        advertisementMapper.updateEntity(advertisement, dto);
        Advertisement updatedAdvertisement = advertisementRepository.save(advertisement);
        return advertisementMapper.toResponseDTO(updatedAdvertisement);
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        if (!advertisementRepository.existsById(id)) {
            throw new ResourceNotFoundException("Anuncio", id);
        }
        advertisementRepository.deleteById(id);
    }

    @Override
    @Transactional
    public void activate(Integer id) {
        Advertisement advertisement = advertisementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Anuncio", id));
        advertisement.setIsActive(true);
        advertisementRepository.save(advertisement);
    }

    @Override
    @Transactional
    public void deactivate(Integer id) {
        Advertisement advertisement = advertisementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Anuncio", id));
        advertisement.setIsActive(false);
        advertisementRepository.save(advertisement);
    }
}
