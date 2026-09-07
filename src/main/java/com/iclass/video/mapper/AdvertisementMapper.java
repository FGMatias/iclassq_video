package com.iclass.video.mapper;

import com.iclass.video.dto.request.advertisement.CreateAdvertisementDTO;
import com.iclass.video.dto.request.advertisement.UpdateAdvertisementDTO;
import com.iclass.video.dto.response.advertisement.AdvertisementInfoDTO;
import com.iclass.video.dto.response.advertisement.AdvertisementResponseDTO;
import com.iclass.video.dto.response.advertisement.AdvertisementSimpleDTO;
import com.iclass.video.entity.Advertisement;
import com.iclass.video.entity.AreaAdvertisement;
import com.iclass.video.entity.Company;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class AdvertisementMapper {
    public Advertisement toEntity(CreateAdvertisementDTO dto, Company company) {
        return Advertisement.builder()
                .company(company)
                .title(dto.getTitle())
                .description(dto.getDescription())
                .eventDate(dto.getEventDate())
                .eventTime(dto.getEventTime())
                .isActive(true)
                .build();
    }

    public void updateEntity(Advertisement advertisement, UpdateAdvertisementDTO dto) {
        if (dto.getTitle() != null) advertisement.setTitle(dto.getTitle());
        if (dto.getDescription() != null) advertisement.setDescription(dto.getDescription());
        if (dto.getEventDate() != null) advertisement.setEventDate(dto.getEventDate());
        if (dto.getEventTime() != null) advertisement.setEventTime(dto.getEventTime());
        if (dto.getIsActive() != null) advertisement.setIsActive(dto.getIsActive());
    }

    public AdvertisementResponseDTO toResponseDTO(Advertisement advertisement) {
        return AdvertisementResponseDTO.builder()
                .id(advertisement.getId())
                .companyId(advertisement.getCompany().getId())
                .companyName(advertisement.getCompany().getName())
                .title(advertisement.getTitle())
                .description(advertisement.getDescription())
                .eventDate(advertisement.getEventDate())
                .eventTime(advertisement.getEventTime())
                .isActive(advertisement.getIsActive())
                .createdAt(advertisement.getCreatedAt())
                .updatedAt(advertisement.getUpdatedAt())
                .build();
    }

    public List<AdvertisementResponseDTO> toResponseDTOList(List<Advertisement> advertisements) {
        return advertisements
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public AdvertisementSimpleDTO toSimpleDTO(AreaAdvertisement areaAdvertisement) {
        Advertisement adv = areaAdvertisement.getAdvertisement();
        return AdvertisementSimpleDTO.builder()
                .id(adv.getId())
                .areaAdvertisementId(areaAdvertisement.getId())
                .title(adv.getTitle())
                .description(adv.getDescription())
                .eventDate(adv.getEventDate())
                .eventTime(adv.getEventTime())
                .startDate(areaAdvertisement.getStartDate())
                .endDate(areaAdvertisement.getEndDate())
                .isActive(adv.getIsActive())
                .orden(areaAdvertisement.getOrden())
                .build();
    }

    public List<AdvertisementSimpleDTO> toSimpleDTOList(List<AreaAdvertisement> areaAdvertisements) {
        return areaAdvertisements
                .stream()
                .map(this::toSimpleDTO)
                .collect(Collectors.toList());
    }

    public AdvertisementInfoDTO toInfoDTO(AreaAdvertisement areaAdvertisement) {
        Advertisement adv = areaAdvertisement.getAdvertisement();
        return AdvertisementInfoDTO.builder()
                .id(adv.getId())
                .title(adv.getTitle())
                .eventDate(adv.getEventDate())
                .eventTime(adv.getEventTime())
                .areaName(areaAdvertisement.getArea().getName())
                .isActive(adv.getIsActive())
                .build();
    }

    public List<AdvertisementInfoDTO> toInfoDTOList(List<AreaAdvertisement> areaAdvertisements) {
        return areaAdvertisements.stream()
                .map(this::toInfoDTO)
                .collect(Collectors.toList());
    }
}
