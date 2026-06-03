package com.ezcloud.onboarding;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManagerFactory;
import java.security.KeyStore;

@SpringBootApplication
public class EmployeeOnboardingAgentApplication {

    public static void main(String[] args) throws Exception {
        configureTls();
        SpringApplication.run(EmployeeOnboardingAgentApplication.class, args);
    }

    // Forces TLS 1.2 before any Spring beans (including Spring AI's HttpClient) are created.
    // Required because Zscaler SSL inspection does not negotiate TLS 1.3 correctly.
    private static void configureTls() throws Exception {
        TrustManagerFactory tmf = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        tmf.init((KeyStore) null);
        SSLContext ctx = SSLContext.getInstance("TLSv1.2");
        ctx.init(null, tmf.getTrustManagers(), null);
        SSLContext.setDefault(ctx);
    }
}
