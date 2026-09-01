package com.iclass.video.dto.request.areaadvertisement;

import lombok.Data;

import java.time.LocalDate;

@Data
public class UpdateAreaAdvertisementDTO {
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer orden;
}
