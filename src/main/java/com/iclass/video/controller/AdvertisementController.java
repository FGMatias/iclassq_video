package com.iclass.video.controller;

import com.iclass.video.dto.request.advertisement.CreateAdvertisementDTO;
import com.iclass.video.dto.request.advertisement.UpdateAdvertisementDTO;
import com.iclass.video.dto.response.advertisement.AdvertisementResponseDTO;
import com.iclass.video.service.AdvertisementService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/advertisement")
@RequiredArgsConstructor
public class AdvertisementController {
    private final AdvertisementService advertisementService;

    @GetMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMINISTRADOR', 'ADMINISTRADOR_EMPRESA', 'ADMINISTRADOR_SUCURSAL')")
    public ResponseEntity<List<AdvertisementResponseDTO>> findAll() {
        return ResponseEntity.ok(advertisementService.findAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMINISTRADOR', 'ADMINISTRADOR_EMPRESA', 'ADMINISTRADOR_SUCURSAL') " +
            "and @advertisementSecurity.canAccess(#id)")
    public ResponseEntity<AdvertisementResponseDTO> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(advertisementService.findById(id));
    }

    @GetMapping("/company/{companyId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMINISTRADOR', 'ADMINISTRADOR_EMPRESA', 'ADMINISTRADOR_SUCURSAL') " +
            "and @advertisementSecurity.canAccessCompany(#companyId)")
    public ResponseEntity<List<AdvertisementResponseDTO>> findByCompany(@PathVariable Integer companyId) {
        return ResponseEntity.ok(advertisementService.findByCompany(companyId));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMINISTRADOR_EMPRESA', 'ADMINISTRADOR_SUCURSAL') " +
            "and @advertisementSecurity.canAccessCompany(#dto.companyId)")
    public ResponseEntity<AdvertisementResponseDTO> create(@RequestBody @Valid CreateAdvertisementDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(advertisementService.create(dto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMINISTRADOR_EMPRESA', 'ADMINISTRADOR_SUCURSAL') " +
            "and @advertisementSecurity.canAccess(#id)")
    public ResponseEntity<AdvertisementResponseDTO> update(
            @PathVariable Integer id,
            @RequestBody @Valid UpdateAdvertisementDTO dto
    ) {
        return ResponseEntity.ok(advertisementService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMINISTRADOR_EMPRESA', 'ADMINISTRADOR_SUCURSAL') " +
            "and @advertisementSecurity.canAccess(#id)")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        advertisementService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/activate")
    @PreAuthorize("hasAnyRole('ADMINISTRADOR_EMPRESA', 'ADMINISTRADOR_SUCURSAL') " +
            "and @advertisementSecurity.canAccess(#id)")
    public ResponseEntity<Void> activate(@PathVariable Integer id) {
        advertisementService.activate(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}/deactivate")
    @PreAuthorize("hasAnyRole('ADMINISTRADOR_EMPRESA', 'ADMINISTRADOR_SUCURSAL') " +
            "and @advertisementSecurity.canAccess(#id)")
    public ResponseEntity<Void> deactivate(@PathVariable Integer id) {
        advertisementService.deactivate(id);
        return ResponseEntity.ok().build();
    }
}