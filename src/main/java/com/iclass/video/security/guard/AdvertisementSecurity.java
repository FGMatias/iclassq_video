package com.iclass.video.security.guard;

import com.iclass.video.repository.AdvertisementRepository;
import com.iclass.video.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component("advertisementSecurity")
@RequiredArgsConstructor
public class AdvertisementSecurity {
    private final AdvertisementRepository advertisementRepository;
    private final SecurityUtils securityUtils;

    public boolean canAccessCompany(Integer companyId) {
        Integer scopedCompanyId = securityUtils.getScopedCompanyId();
        return scopedCompanyId == null || scopedCompanyId.equals(companyId);
    }

    public boolean canAccess(Integer advertisementId) {
        Integer scopedCompanyId = securityUtils.getScopedCompanyId();
        if (scopedCompanyId == null) return true;
        return advertisementRepository.existsByIdAndCompany_Id(advertisementId, scopedCompanyId);
    }
}
