package com.iclass.video.security.guard;

import com.iclass.video.repository.VideoRepository;
import com.iclass.video.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component("videoSecurity")
@RequiredArgsConstructor
public class VideoSecurity {
    private final VideoRepository videoRepository;
    private final SecurityUtils securityUtils;

    public boolean canAccessCompany(Integer companyId) {
        Integer scopedCompanyId = securityUtils.getScopedCompanyId();
        return scopedCompanyId == null || scopedCompanyId.equals(companyId);
    }

    public boolean canAccess(Integer videoId) {
        Integer scopedCompanyId = securityUtils.getScopedCompanyId();
        if (scopedCompanyId == null) return true;
        return videoRepository.existsByIdAndCompany_Id(videoId, scopedCompanyId);
    }
}
