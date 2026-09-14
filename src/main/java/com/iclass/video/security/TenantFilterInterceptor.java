package com.iclass.video.security;

import jakarta.persistence.EntityManager;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.hibernate.Session;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
@RequiredArgsConstructor
public class TenantFilterInterceptor implements HandlerInterceptor {
    private final EntityManager entityManager;
    private final SecurityUtils securityUtils;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && !(auth instanceof AnonymousAuthenticationToken)) {
            Integer scopedCompanyId = securityUtils.getScopedCompanyId();
            if (scopedCompanyId != null) {
                entityManager.unwrap(Session.class)
                        .enableFilter("tenantFilter")
                        .setParameter("companyId", scopedCompanyId);
            }
        }
        return true;
    }
}
