package com.iclass.video.controller;

import com.iclass.video.dto.request.areaadvertisement.CreateAreaAdvertisementDTO;
import com.iclass.video.dto.request.areaadvertisement.SyncAreaAdvertisementDTO;
import com.iclass.video.dto.request.areaadvertisement.UpdateAreaAdvertisementDTO;
import com.iclass.video.dto.response.areaadvertisement.AreaAdvertisementResponseDTO;
import com.iclass.video.exception.BadRequestException;
import com.iclass.video.security.SecurityUtils;
import com.iclass.video.service.AreaAdvertisementService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/area-advertisement")
@RequiredArgsConstructor
public class AreaAdvertisementController {
    private final AreaAdvertisementService areaAdvertisementService;
    private final SecurityUtils securityUtils;

    @GetMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMINISTRADOR', 'ADMINISTRADOR_EMPRESA', 'ADMINISTRADOR_SUCURSAL') " +
            "and (#areaId == null or @areaAdvertisementSecurity.canAccessArea(#areaId)) " +
            "and (#branchId == null or @areaAdvertisementSecurity.canAccessBranch(#branchId))")
    public ResponseEntity<List<AreaAdvertisementResponseDTO>> findAll(
            @RequestParam(required = false) Integer areaId,
            @RequestParam(required = false) Integer branchId
    ) {
        List<AreaAdvertisementResponseDTO> response;

        if (areaId != null) {
            response = areaAdvertisementService.findByArea(areaId);
        } else if (branchId != null) {
            response = areaAdvertisementService.findByBranch(branchId);
        } else {
            throw new BadRequestException("Debe indicar areaId o branchId");
        }

        return ResponseEntity.ok(response);
    }

    @PutMapping("/area/{areaId}/sync")
    @PreAuthorize("hasAnyRole('SUPER_ADMINISTRADOR', 'ADMINISTRADOR_EMPRESA', 'ADMINISTRADOR_SUCURSAL') " +
            "and @areaAdvertisementSecurity.canAccessArea(#areaId)")
    public ResponseEntity<Void> sync(
            @PathVariable Integer areaId,
            @RequestBody @Valid SyncAreaAdvertisementDTO dto
    ) {
        Integer userId = securityUtils.getCurrentUserId();
        areaAdvertisementService.syncArea(areaId, dto, userId);
        return ResponseEntity.ok().build();
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMINISTRADOR', 'ADMINISTRADOR_EMPRESA', 'ADMINISTRADOR_SUCURSAL') " +
            "and @areaAdvertisementSecurity.canAssignToArea(#dto)")
    public ResponseEntity<AreaAdvertisementResponseDTO> create(@RequestBody @Valid CreateAreaAdvertisementDTO dto) {
        Integer userId = securityUtils.getCurrentUserId();
        AreaAdvertisementResponseDTO response = areaAdvertisementService.create(dto, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMINISTRADOR', 'ADMINISTRADOR_EMPRESA', 'ADMINISTRADOR_SUCURSAL') " +
            "and @areaAdvertisementSecurity.canAccessAssignment(#id)")
    public ResponseEntity<AreaAdvertisementResponseDTO> updateAssignment(
            @PathVariable Integer id,
            @RequestBody @Valid UpdateAreaAdvertisementDTO dto
    ) {
        Integer userId = securityUtils.getCurrentUserId();
        return ResponseEntity.ok(areaAdvertisementService.updateAssignment(id, dto, userId));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMINISTRADOR', 'ADMINISTRADOR_EMPRESA', 'ADMINISTRADOR_SUCURSAL') " +
            "and @areaAdvertisementSecurity.canAccessAssignment(#id)")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        Integer userId = securityUtils.getCurrentUserId();
        areaAdvertisementService.delete(id, userId);
        return ResponseEntity.noContent().build();
    }
}