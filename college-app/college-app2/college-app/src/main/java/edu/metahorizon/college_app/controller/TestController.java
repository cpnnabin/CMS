package edu.metahorizon.college_app.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/test")
@CrossOrigin(origins = "*")
public class TestController {

    @GetMapping("/public")
    public Map<String, String> publicEndpoint() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "This is a public endpoint - no authentication required");
        response.put("status", "success");
        return response;
    }

    @GetMapping("/authenticated")
    public Map<String, Object> authenticatedEndpoint() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Map<String, Object> response = new HashMap<>();
        response.put("message", "This endpoint requires authentication");
        response.put("username", authentication.getName());
        response.put("authorities", authentication.getAuthorities());
        response.put("status", "success");
        return response;
    }

    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public Map<String, Object> adminEndpoint() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Map<String, Object> response = new HashMap<>();
        response.put("message", "This endpoint is only for ADMIN users");
        response.put("username", authentication.getName());
        response.put("role", "ADMIN");
        response.put("status", "success");
        return response;
    }

    @GetMapping("/student")
    @PreAuthorize("hasRole('STUDENT')")
    public Map<String, Object> studentEndpoint() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Map<String, Object> response = new HashMap<>();
        response.put("message", "This endpoint is only for STUDENT users");
        response.put("username", authentication.getName());
        response.put("role", "STUDENT");
        response.put("status", "success");
        return response;
    }

    @GetMapping("/teacher")
    @PreAuthorize("hasRole('TEACHER')")
    public Map<String, Object> teacherEndpoint() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Map<String, Object> response = new HashMap<>();
        response.put("message", "This endpoint is only for TEACHER users");
        response.put("username", authentication.getName());
        response.put("role", "TEACHER");
        response.put("status", "success");
        return response;
    }

    @GetMapping("/student-or-teacher")
    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER')")
    public Map<String, Object> studentOrTeacherEndpoint() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Map<String, Object> response = new HashMap<>();
        response.put("message", "This endpoint is for STUDENT or TEACHER users");
        response.put("username", authentication.getName());
        response.put("authorities", authentication.getAuthorities());
        response.put("status", "success");
        return response;
    }
} 