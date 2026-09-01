package com.iclass.video.service;

import com.iclass.video.dto.request.advertisement.CreateAdvertisementDTO;
import com.iclass.video.dto.request.advertisement.UpdateAdvertisementDTO;
import com.iclass.video.dto.response.advertisement.AdvertisementResponseDTO;

import java.util.List;

public interface AdvertisementService {
    List<AdvertisementResponseDTO> findAll();
    List<AdvertisementResponseDTO> findByCompany(Integer companyId);
    AdvertisementResponseDTO findById(Integer id);
    AdvertisementResponseDTO create(CreateAdvertisementDTO dto);
    AdvertisementResponseDTO update(Integer id, UpdateAdvertisementDTO dto);
    void delete(Integer id);
    void activate(Integer id);
    void deactivate(Integer id);
}
