package org.example.Controller;

import org.example.Entity.User;
import org.example.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
public class LoginController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder; // make sure this bean is defined in your config

    // Show the login page
    @GetMapping("/login")
    public String loginPage() {
        return "login";  // Thymeleaf template login.html
    }

    // Handle login form submission
    @PostMapping("/login")
    public String processLogin(@RequestParam("email") String email,
                               @RequestParam("password") String password,
                               Model model) {

        Optional<User> optionalUser = userRepository.findByUsername(email);

        if (optionalUser.isPresent()) {
            User user = optionalUser.get();

            // Check if user is active and password matches hashed password in DB
            if (user.getActive() != null && user.getActive() &&
                    passwordEncoder.matches(password, user.getPassword())) {

                model.addAttribute("loginSuccess", "Login successful!");

                // Redirect user based on role
                String role = user.getRole();

                return switch (role.toLowerCase()) {
                    case "admin" -> "redirect:/admin/dashboard";
                    case "manager" -> "redirect:/manager/dashboard";
                    case "staff" -> "redirect:/staff/dashboard";
                    default -> {
                        // Unknown role, redirect to a default page or error page
                        model.addAttribute("error", "User role is not recognized.");
                        yield "login";
                    }
                };
            }
        }

        // If login fails (wrong credentials or inactive user)
        model.addAttribute("error", "Invalid email or password");
        return "login";
    }
}
