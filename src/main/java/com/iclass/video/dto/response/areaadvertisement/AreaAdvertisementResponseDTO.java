package com.iclass.video.dto.response.areaadvertisement;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AreaAdvertisementResponseDTO {
    private Integer id;
    private Integer advertisementId;
    private String advertisementTitle;
    private LocalDate eventDate;
    private LocalTime eventTime;
    private Boolean advertisementIsActive;
    private Integer areaId;
    private String areaName;
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer orden;
    private LocalDateTime createdAt;
}
