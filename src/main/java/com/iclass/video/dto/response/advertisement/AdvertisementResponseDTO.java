package com.iclass.video.dto.response.advertisement;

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
public class AdvertisementResponseDTO {
    private Integer id;
    private Integer companyId;
    private String companyName;
    private String title;
    private String description;
    private LocalDate eventDate;
    private LocalTime eventTime;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
