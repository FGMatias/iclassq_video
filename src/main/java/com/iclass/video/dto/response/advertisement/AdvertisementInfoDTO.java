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
public class AdvertisementInfoDTO {
    private Integer id;
    private String title;
    private LocalDate eventDate;
    private LocalTime eventTime;
    private String areaName;
    private Boolean isActive;
}
