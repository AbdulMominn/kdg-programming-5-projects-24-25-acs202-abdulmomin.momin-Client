package be.kdg.programming5.movieinfoproject.controllers.mvc;

import be.kdg.programming5.movieinfoproject.domain.Role;
import be.kdg.programming5.movieinfoproject.domain.User;
import be.kdg.programming5.movieinfoproject.services.UserService;
import jakarta.validation.Valid;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class SignupController {
    private final UserService userService;
    private final BCryptPasswordEncoder passwordEncoder;

    public SignupController(BCryptPasswordEncoder passwordEncoder, UserService userService) {
        this.passwordEncoder = passwordEncoder;
        this.userService = userService;
    }


    @GetMapping("/signup")
    public String signUp(){
        return "signup";
    }

    @PostMapping("/signup")
    public String signUpUser(@RequestParam String email, @RequestParam String password, Model model) {
        System.out.println("🔴 SIGNUP METHOD CALLED");  // Debugging
        User user = new User();
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole(Role.USER);
        userService.createUser(user);
        System.out.println("✅ User to Save: " + user); // Debugging
        return "redirect:/login";
    }


}
