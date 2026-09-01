package com.iclass.video.service;

import com.iclass.video.dto.request.areaadvertisement.CreateAreaAdvertisementDTO;
import com.iclass.video.dto.request.areaadvertisement.SyncAreaAdvertisementDTO;
import com.iclass.video.dto.request.areaadvertisement.UpdateAreaAdvertisementDTO;
import com.iclass.video.dto.response.areaadvertisement.AreaAdvertisementResponseDTO;

import java.util.List;

public interface AreaAdvertisementService {
    List<AreaAdvertisementResponseDTO> findByArea(Integer areaId);
    List<AreaAdvertisementResponseDTO> findByBranch(Integer branchId);
    AreaAdvertisementResponseDTO create(CreateAreaAdvertisementDTO dto, Integer userId);
    AreaAdvertisementResponseDTO updateAssignment(Integer id, UpdateAreaAdvertisementDTO dto, Integer userId);
    void syncArea(Integer areaId, SyncAreaAdvertisementDTO dto, Integer userId);
    void delete(Integer id, Integer userId);
}
