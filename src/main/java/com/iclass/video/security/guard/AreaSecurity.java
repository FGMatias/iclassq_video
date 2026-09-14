package com.iclass.video.security.guard;

import com.iclass.video.dto.request.area.CreateAreaDTO;
import com.iclass.video.repository.AreaRepository;
import com.iclass.video.repository.BranchRepository;
import com.iclass.video.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component("areaSecurity")
@RequiredArgsConstructor
public class AreaSecurity {
    private final AreaRepository areaRepository;
    private final BranchRepository branchRepository;
    private final SecurityUtils securityUtils;

    public boolean canAccessBranch(Integer branchId) {
        Integer scopedCompanyId = securityUtils.getScopedCompanyId();
        return scopedCompanyId == null || branchRepository.existsByIdAndCompany_Id(branchId, scopedCompanyId);
    }

    public boolean canAccess(Integer areaId) {
        Integer scopedCompanyId = securityUtils.getScopedCompanyId();
        if (scopedCompanyId == null) return true;;
        return areaRepository.existByIdAndBranch_Company_Id(areaId, scopedCompanyId);
    }

    public boolean canCreateInBranch(CreateAreaDTO dto) {
        return canAccessBranch(dto.getBranchId());
    }
}
