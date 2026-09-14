package com.iclass.video.security.guard;

import com.iclass.video.repository.BranchRepository;
import com.iclass.video.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component("branchSecurity")
@RequiredArgsConstructor
public class BranchSecurity {
    private final BranchRepository branchRepository;
    private final SecurityUtils securityUtils;

    public boolean canAccessCompany(Integer companyId) {
        Integer scopedCompanyId = securityUtils.getScopedCompanyId();
        return scopedCompanyId == null || scopedCompanyId.equals(companyId);
    }

    public boolean canAccess(Integer branchId) {
        Integer scopedCompanyId = securityUtils.getScopedCompanyId();
        if (scopedCompanyId == null) return true;
        return branchRepository.existsByIdAndCompany_Id(branchId, scopedCompanyId);
    }

    public boolean canCreateInCompany(com.iclass.video.dto.request.branch.CreateBranchDTO dto) {
        return canAccessCompany(dto.getCompanyId());
    }
}