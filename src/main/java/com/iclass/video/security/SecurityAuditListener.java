package com.iclass.video.security;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.security.authorization.event.AuthorizationDeniedEvent;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class SecurityAuditListener {
    @EventListener
    public void onAuthorizationDenied(AuthorizationDeniedEvent<?> event) {
        String username = event.getAuthentication().get().getName();
        log.warn("SECURITY_AUDIT | ACCESO_DENEGADO | usuario={} | recurso={}", username, event.getSource());
    }
}
