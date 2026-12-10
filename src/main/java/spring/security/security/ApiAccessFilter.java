package spring.security.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public final class ApiAccessFilter extends OncePerRequestFilter {
    private final byte[] expectedAuthorization;

    public ApiAccessFilter(String accessKey) {
        if (!accessKey.matches("[0-9a-f]{64}")) {
            throw new IllegalArgumentException("EXPENSE_ACCESS_KEY must be a randomly generated 64-digit lowercase hex key");
        }
        expectedAuthorization = ("Bearer " + accessKey).getBytes(StandardCharsets.UTF_8);
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        // Uptime monitors and the Docker healthcheck call this without the key; it only reports UP/DOWN.
        return "GET".equals(request.getMethod()) && "/actuator/health".equals(request.getRequestURI());
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        response.setHeader(HttpHeaders.CACHE_CONTROL, "no-store");
        String authorization = request.getHeader(HttpHeaders.AUTHORIZATION);
        if (authorization == null || !MessageDigest.isEqual(expectedAuthorization, authorization.getBytes(StandardCharsets.UTF_8))) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
        chain.doFilter(request, response);
    }
}
