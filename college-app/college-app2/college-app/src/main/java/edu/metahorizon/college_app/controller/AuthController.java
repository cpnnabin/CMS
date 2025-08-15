package edu.metahorizon.college_app.controller;

import edu.metahorizon.college_app.dto.RegistrationDto;
import edu.metahorizon.college_app.entity.User;
import edu.metahorizon.college_app.entity.UserRole;
import edu.metahorizon.college_app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @GetMapping("/auth/login")
    public String showLoginPage(@RequestParam(required = false) String error, Model model) {
        if (error != null) {
            model.addAttribute("error", "Invalid username or password");
        }
        return "auth/login"; // Remove the leading slash
    }

    // Show registration form
    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new RegistrationDto());
        return "auth/register"; // templates/auth1234/register.html
    }

    // Process registration
    @PostMapping("/register")
    public String processRegistration(@ModelAttribute("user") RegistrationDto registrationDto,
                                      Model model) {
        if (userRepository.existsByUsername(registrationDto.getUsername())) {
            model.addAttribute("error", "Username already exists");
            return "auth/register";
        }

        if (userRepository.existsByEmail(registrationDto.getEmail())) {
            model.addAttribute("error", "Email already registered");
            return "auth/register";
        }

        User user = new User();
        user.setUsername(registrationDto.getUsername());
        user.setPassword(passwordEncoder.encode(registrationDto.getPassword()));
        user.setEmail(registrationDto.getEmail());
        user.setFirstName(registrationDto.getFirstName());
        user.setLastName(registrationDto.getLastName());
        user.setRole(UserRole.STUDENT);

        userRepository.save(user);

        return "redirect:/auth/login?registered=true";

    }


}