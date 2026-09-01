package com.iclass.video.dto.request.areaadvertisement;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CreateAreaAdvertisementDTO {
    @NotNull(message = "El área es obligatoria")
    private Integer areaId;

    @NotNull(message = "El anuncio es obligatorio")
    private Integer advertisementId;

    private LocalDate startDate;
    private LocalDate endDate;
    private Integer orden;
}
