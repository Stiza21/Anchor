/*
package com.example.anchor.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Component
public class RoleFilter extends OncePerRequestFilter {
    
    // Define endpoint to required role mapping
    private static final Map<String, String[]> ENDPOINT_ROLES = new HashMap<>();
    
    static {
        // Admin only endpoints
        ENDPOINT_ROLES.put("/admin/", new String[]{"admin"});
        ENDPOINT_ROLES.put("/api/admin/", new String[]{"admin"});
        
        // Member and admin endpoints (protected but not admin-only)
        ENDPOINT_ROLES.put("/dashboard", new String[]{"member", "admin"});
        ENDPOINT_ROLES.put("/profile", new String[]{"member", "admin"});
    }
    
    @Override
    protected void doFilterInternal(HttpServletRequest request, 
                                  HttpServletResponse response, 
                                  FilterChain filterChain)
            throws ServletException, IOException {
        
        String path = request.getRequestURI();
        
        // Check if the path requires specific roles
        for (Map.Entry<String, String[]> entry : ENDPOINT_ROLES.entrySet()) {
            if (path.startsWith(entry.getKey())) {
                String[] requiredRoles = entry.getValue();
                
                HttpSession session = request.getSession(false);
                if (session == null) {
                    sendUnauthorized(response);
                    return;
                }
                
                String userRole = (String) session.getAttribute("peran");
                if (userRole == null) {
                    sendUnauthorized(response);
                    return;
                }
                
                // Check if user has required role
                boolean hasRole = false;
                for (String requiredRole : requiredRoles) {
                    if (requiredRole.equals(userRole)) {
                        hasRole = true;
                        break;
                    }
                }
                
                if (!hasRole) {
                    sendForbidden(response);
                    return;
                }
                
                break;
            }
        }
        
        filterChain.doFilter(request, response);
    }
    
    private void sendUnauthorized(HttpServletResponse response) throws IOException {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json");
        response.getWriter().write(
            "{\"success\": false, \"message\": \"Silakan login terlebih dahulu\"}"
        );
    }
    
    private void sendForbidden(HttpServletResponse response) throws IOException {
        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        response.setContentType("application/json");
        response.getWriter().write(
            "{\"success\": false, \"message\": \"Akses ditolak. Anda tidak memiliki izin untuk mengakses halaman ini.\"}"
        );
    }
}

 */