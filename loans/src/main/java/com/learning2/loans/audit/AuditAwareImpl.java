package com.learning2.loans.audit;

import org.springframework.data.domain.AuditorAware;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component( "auditorAwareImpl")
public class AuditAwareImpl implements AuditorAware<String> {

    /**
     * Returns Current Auditor of the Application
     * @return
     */
    @Override
    public Optional<String> getCurrentAuditor() {
        return Optional.of("Loans_Ms");
    }
}
