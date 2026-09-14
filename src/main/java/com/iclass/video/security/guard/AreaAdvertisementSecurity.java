package com.iclass.video.security.guard;

import com.iclass.video.dto.request.areaadvertisement.CreateAreaAdvertisementDTO;
import com.iclass.video.repository.AreaAdvertisementRepository;
import com.iclass.video.repository.AreaRepository;
import com.iclass.video.repository.BranchRepository;
import com.iclass.video.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component("areaAdvertisementSecurity")
@RequiredArgsConstructor
public class AreaAdvertisementSecurity {
    private final AreaAdvertisementRepository areaAdvertisementRepository;
    private final AreaRepository areaRepository;
    private final BranchRepository branchRepository;
    private final SecurityUtils securityUtils;

    public boolean canAccessArea(Integer areaId) {
        Integer scopedCompanyId = securityUtils.getScopedCompanyId();
        return scopedCompanyId == null || areaRepository.existByIdAndBranch_Company_Id(areaId, scopedCompanyId);
    }

    public boolean canAccessBranch(Integer branchId) {
        Integer scopedCompanyId = securityUtils.getScopedCompanyId();
        return scopedCompanyId == null || branchRepository.existsByIdAndCompany_Id(branchId, scopedCompanyId);
    }

    public boolean canAssignToArea(CreateAreaAdvertisementDTO dto) {
        return canAccessArea(dto.getAreaId());
    }

    public boolean canAccessAssignment(Integer areaAdvertisementId) {
        Integer scopedCompanyId = securityUtils.getScopedCompanyId();
        if (scopedCompanyId == null) return true;
        return areaAdvertisementRepository.findById(areaAdvertisementId)
                .map(aa -> aa.getArea().getBranch().getCompany().getId().equals(scopedCompanyId))
                .orElse(true);
    }
}
