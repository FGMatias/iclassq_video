package com.iclass.video.mapper;

import com.iclass.video.dto.response.areaadvertisement.AreaAdvertisementResponseDTO;
import com.iclass.video.entity.Advertisement;
import com.iclass.video.entity.Area;
import com.iclass.video.entity.AreaAdvertisement;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class AreaAdvertisementMapper {
    public AreaAdvertisement toEntity(
            Advertisement advertisement,
            Area area,
            LocalDate startDate,
            LocalDate endDate,
            Integer orden
    ) {
        return AreaAdvertisement.builder()
                .advertisement(advertisement)
                .area(area)
                .startDate(startDate)
                .endDate(endDate)
                .orden(orden)
                .build();
    }

    public AreaAdvertisementResponseDTO toResponseDTO(AreaAdvertisement areaAdvertisement) {
        return AreaAdvertisementResponseDTO.builder()
                .id(areaAdvertisement.getId())
                .advertisementId(areaAdvertisement.getAdvertisement().getId())
                .advertisementTitle(areaAdvertisement.getAdvertisement().getTitle())
                .eventDate(areaAdvertisement.getAdvertisement().getEventDate())
                .eventTime(areaAdvertisement.getAdvertisement().getEventTime())
                .areaId(areaAdvertisement.getArea().getId())
                .areaName(areaAdvertisement.getArea().getName())
                .startDate(areaAdvertisement.getStartDate())
                .endDate(areaAdvertisement.getEndDate())
                .orden(areaAdvertisement.getOrden())
                .createdAt(areaAdvertisement.getCreatedAt())
                .build();
    }

    public List<AreaAdvertisementResponseDTO> toResponseDTOList(List<AreaAdvertisement> areaAdvertisements) {
        return areaAdvertisements.stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }
}
