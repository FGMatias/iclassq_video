package com.iclass.video.service;

import com.iclass.video.dto.request.company.CreateCompanyDTO;
import com.iclass.video.dto.request.company.UpdateCompanyDTO;
import com.iclass.video.dto.response.company.CompanyDetailDTO;
import com.iclass.video.dto.response.company.CompanyLogoUploadResponseDTO;
import com.iclass.video.dto.response.company.CompanyResponseDTO;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface CompanyService {
    List<CompanyResponseDTO> findAll();
    CompanyResponseDTO findById(Integer id);
    CompanyResponseDTO create(CreateCompanyDTO dto);
    CompanyResponseDTO update(Integer id, UpdateCompanyDTO dto);
    CompanyDetailDTO detail(Integer id);
    CompanyLogoUploadResponseDTO uploadLogo(Integer id, MultipartFile file);
    ResponseEntity<Resource> getLogo(Integer id);
    void delete(Integer id);
    void activate(Integer id);
    void deactivate(Integer id);
}
