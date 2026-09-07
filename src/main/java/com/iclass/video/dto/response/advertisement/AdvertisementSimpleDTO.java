package com.iclass.video.dto.response.advertisement;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdvertisementSimpleDTO {
    private Integer id;
    private Integer areaAdvertisementId;
    private String title;
    private String description;
    private LocalDate eventDate;
    private LocalTime eventTime;
    private LocalDate startDate;
    private LocalDate endDate;
    private Boolean isActive;
    private Integer orden;
}
