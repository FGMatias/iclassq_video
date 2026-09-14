package com.iclass.video.security.guard;

import com.iclass.video.dto.request.device.CreateDeviceDTO;
import com.iclass.video.dto.request.device.DeviceAssignAreaDTO;
import com.iclass.video.repository.AreaRepository;
import com.iclass.video.repository.BranchRepository;
import com.iclass.video.repository.DeviceRepository;
import com.iclass.video.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component("deviceSecurity")
@RequiredArgsConstructor
public class DeviceSecurity {
    private final DeviceRepository deviceRepository;
    private final AreaRepository areaRepository;
    private final BranchRepository branchRepository;
    private final SecurityUtils securityUtils;

    public boolean canAccessArea(Integer areaId) {
        Integer scopedCompanyId = securityUtils.getScopedCompanyId();
        return scopedCompanyId == null || areaRepository.existsByIdAndBranch_Company_Id(areaId, scopedCompanyId);
    }

    public boolean canAccessBranch(Integer branchId) {
        Integer scopedCompanyId = securityUtils.getScopedCompanyId();
        return scopedCompanyId == null || branchRepository.existsByIdAndCompany_Id(branchId, scopedCompanyId);
    }

    public boolean canAccess(Integer deviceId) {
        Integer scopedCompanyId = securityUtils.getScopedCompanyId();
        if (scopedCompanyId == null) return true;
        return deviceRepository.existsByIdAndBranch_Company_Id(deviceId, scopedCompanyId);
    }

    public boolean canCreateInArea(CreateDeviceDTO dto) {
        return canAccessArea(dto.getAreaId());
    }

    public boolean canReassignToArea(DeviceAssignAreaDTO dto) {
        return canAccessArea(dto.getAreaId());
    }
}
