package com.example.anchor.common;

import jakarta.servlet.http.HttpSession;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class AuthorizationAspect {

    @Before("@annotation(requiredRole)")
    public void authorize(JoinPoint joinPoint, RequiredRole requiredRole) throws Throwable {
        HttpSession session = null;
        String[] rolesLegal = requiredRole.value();

        if (Arrays.asList(rolesLegal).contains("*")) {
            return;
        }

        for (Object arg : joinPoint.getArgs()) {
            if (arg instanceof HttpSession) {
                session = (HttpSession) arg;
                break;
            }
        }

        if (session == null || session.getAttribute("peran") == null) {
            throw new IllegalAccessException("Login dulu bos");
        }


        String userRole = (String) session.getAttribute("peran");

        boolean flag = false;
        for (String role : rolesLegal) {
            if (role.equalsIgnoreCase(userRole)) {
                flag = true;
                break;
            }
        }

        if (!flag) {
            throw new IllegalAccessException("Ilegal kamu nak");
        }
    }
}