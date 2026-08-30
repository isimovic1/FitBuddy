package hr.algebra.FitBuddy.listener;

import hr.algebra.FitBuddy.model.LoginAudit;
import hr.algebra.FitBuddy.repository.LoginAuditRepository;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.security.authentication.event.AuthenticationSuccessEvent;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class AuthenticationSuccessListener {
    private final LoginAuditRepository repository;

    @EventListener
    public void onSuccess(AuthenticationSuccessEvent event) {
        String username = event.getAuthentication().getName();
        String ip = extractIp();

        LoginAudit loginAudit = new LoginAudit(null, username, LocalDateTime.now(), ip);
        repository.save(loginAudit);
    }

    private String extractIp() {
        try {
            ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.currentRequestAttributes();
            HttpServletRequest request = attributes.getRequest();
            return request.getRemoteAddr();
        } catch (IllegalStateException e) {
            return "unknown";
        }
    }
}
