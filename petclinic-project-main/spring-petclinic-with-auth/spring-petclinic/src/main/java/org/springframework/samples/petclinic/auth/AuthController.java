package org.springframework.samples.petclinic.auth;

import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/login")
    public String showLoginPage() {
        return "auth/login";
    }

    @GetMapping("/register")
    public String showRegisterPage(Model model) {
        model.addAttribute("registrationForm", new RegistrationForm());
        return "auth/register";
    }

    @PostMapping("/register")
    public String processRegistration(@Valid RegistrationForm form, BindingResult result,
            Model model, RedirectAttributes redirectAttributes) {

        if (!form.passwordsMatch()) {
            result.rejectValue("confirmPassword", "error.form", "Passwords do not match");
        }

        if (userRepository.existsByUsername(form.getUsername())) {
            result.rejectValue("username", "error.form", "Username is already taken");
        }

        if (userRepository.existsByEmail(form.getEmail())) {
            result.rejectValue("email", "error.form", "Email is already registered");
        }

        if (result.hasErrors()) {
            return "auth/register";
        }

        User user = new User();
        user.setUsername(form.getUsername());
        user.setEmail(form.getEmail());
        user.setPassword(passwordEncoder.encode(form.getPassword()));
        user.setRole("USER");
        user.setEnabled(true);

        userRepository.save(user);

        redirectAttributes.addFlashAttribute("successMessage",
            "Account created successfully! Please log in.");
        return "redirect:/login";
    }
}
