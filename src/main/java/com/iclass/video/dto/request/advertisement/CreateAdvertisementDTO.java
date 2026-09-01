package com.iclass.video.dto.request.advertisement;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class CreateAdvertisementDTO {
    @NotNull(message = "La empresa es obligatoria")
    private Integer companyId;

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 150)
    private String title;

    private String description;

    @NotNull(message = "La fecha del anuncio es obligatoria")
    private LocalDate eventDate;

    @NotNull(message = "La hora del anuncio es obligatoria")
    private LocalTime eventTime;
}
