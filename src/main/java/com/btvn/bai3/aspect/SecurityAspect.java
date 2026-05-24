package com.btvn.bai3.aspect;
import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Aspect
@Component
public class SecurityAspect {

    private HttpServletRequest getCurrentRequest() {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes == null) {
            throw new IllegalStateException("No active HTTP request context found.");
        }
        return attributes.getRequest();
    }

    @Before("@annotation(com.btvn.bai3.annotation.RequireOtp)")
    public void validateOtp() {
        HttpServletRequest request = getCurrentRequest();
        String otpHeader = request.getHeader("X-OTP");

        if (otpHeader == null || !otpHeader.equals("123456")) {
            throw new SecurityException("Unauthorized: Invalid or missing OTP code.");
        }
    }

    @Before("@annotation(com.btvn.bai3.annotation.RequireManagerApproval)")
    public void validateManagerRole() {
        HttpServletRequest request = getCurrentRequest();
        String roleHeader = request.getHeader("X-Role");

        if (roleHeader == null || !roleHeader.equalsIgnoreCase("MANAGER")) {
            throw new SecurityException("Access Denied: High-privilege action requires MANAGER role.");
        }
    }
}