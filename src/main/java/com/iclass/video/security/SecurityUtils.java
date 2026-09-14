package com.iclass.video.security;

import com.iclass.video.entity.User;
import com.iclass.video.constants.RoleConstants;
import com.iclass.video.exception.BadRequestException;
import com.iclass.video.exception.UnauthorizedException;
import com.iclass.video.repository.UserBranchRepository;
import com.iclass.video.repository.UserCompanyRepository;
import com.iclass.video.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

@Component
public class SecurityUtils {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserCompanyRepository userCompanyRepository;

    @Autowired
    private UserBranchRepository userBranchRepository;

    public User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()) {
            throw new UnauthorizedException("No hay usuario autenticado");
        }

        Object principal = authentication.getPrincipal();

        if (principal instanceof UserDetails) {
            String username = ((UserDetails) principal).getUsername();
            return userRepository.findByUsername(username)
                    .orElseThrow(() -> new UnauthorizedException("Usuario no encontrado"));
        }

        throw new UnauthorizedException("Principal no válido");
    }

    public Integer getCurrentUserId() {
        return getCurrentUser().getId();
    }

    public String getCurrentUsername() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()) {
            throw new UnauthorizedException("No hay usuario autenticado");
        }

        return authentication.getName();
    }

    public Integer getScopedCompanyId() {
        User currentUser = getCurrentUser();
        int roleId = currentUser.getRole().getId();

        switch (roleId) {
            case RoleConstants.ID_SUPER_ADMINISTRADOR:
                return null;
            case RoleConstants.ID_ADMINISTRADOR_EMPRESA:
                return userCompanyRepository.findFirstByUser_Id(currentUser.getId())
                        .orElseThrow(() -> new BadRequestException("El administrador no tiene una empresa asignada."))
                        .getCompany().getId();
            case RoleConstants.ID_ADMINISTRADOR_SUCURSAL:
                return userBranchRepository.findFirstByUser_Id(currentUser.getId())
                        .orElseThrow(() -> new BadRequestException("El administrador no tiene una sucursal asignada."))
                        .getBranch().getId();
            default:
                throw new UnauthorizedException("El rol actual no tiene una política de acceso a datos definida");
        }
    }
}
