package com.iclass.video.dto.request.areaadvertisement;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class SyncAreaAdvertisementDTO {
    @NotNull
    private List<@Valid AdvertisementAssigment> advertisements;

    @Data
    public static class AdvertisementAssigment {
        @NotNull(message = "El anuncio es obligatorio")
        private Integer advertisementId;

        private LocalDate startDate;
        private LocalDate endDate;
        private Boolean isActive = true;
        private Integer orden;
    }
}
