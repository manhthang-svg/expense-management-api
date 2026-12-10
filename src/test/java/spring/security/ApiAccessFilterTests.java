package spring.security;

import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockFilterChain;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import spring.security.security.ApiAccessFilter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ApiAccessFilterTests {
    private static final String KEY = "ab".repeat(32);
    private final ApiAccessFilter filter = new ApiAccessFilter(KEY);

    @Test
    void requiresAConfiguredKey() {
        assertThrows(IllegalArgumentException.class, () -> new ApiAccessFilter(""));
    }

    @Test
    void rejectsMissingOrIncorrectCredentialsBeforeCallingTheApi() throws Exception {
        for (String authorization : new String[] {null, "Bearer " + "cd".repeat(32)}) {
            var request = new MockHttpServletRequest("GET", "/api/categories");
            if (authorization != null) request.addHeader("Authorization", authorization);
            var response = new MockHttpServletResponse();
            var chain = new MockFilterChain();

            filter.doFilter(request, response, chain);

            assertEquals(401, response.getStatus());
            assertNull(chain.getRequest());
        }
    }

    @Test
    void forwardsRequestsWithTheConfiguredKey() throws Exception {
        var request = new MockHttpServletRequest("GET", "/api/categories");
        request.addHeader("Authorization", "Bearer " + KEY);
        var response = new MockHttpServletResponse();
        var chain = new MockFilterChain();

        filter.doFilter(request, response, chain);

        assertSame(request, chain.getRequest());
        assertEquals("no-store", response.getHeader("Cache-Control"));
    }

    @Test
    void letsHealthChecksThroughWithoutTheKey() throws Exception {
        var request = new MockHttpServletRequest("GET", "/actuator/health");
        var chain = new MockFilterChain();

        filter.doFilter(request, new MockHttpServletResponse(), chain);

        assertSame(request, chain.getRequest());
    }

    @Test
    void keepsOtherActuatorPathsAndMethodsBehindTheKey() throws Exception {
        for (var request : new MockHttpServletRequest[] {
                new MockHttpServletRequest("GET", "/actuator/env"),
                new MockHttpServletRequest("POST", "/actuator/health")}) {
            var response = new MockHttpServletResponse();
            var chain = new MockFilterChain();

            filter.doFilter(request, response, chain);

            assertEquals(401, response.getStatus());
            assertNull(chain.getRequest());
        }
    }
}
