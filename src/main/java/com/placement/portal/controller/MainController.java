package com.placement.portal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.placement.portal.model.User;
import com.placement.portal.repository.UserRepository;
import com.placement.portal.repository.MaterialRepository;
import com.placement.portal.repository.QuestionRepository;
import java.util.Map;
import com.placement.portal.model.Question;
@Controller
public class MainController {

    @Autowired
    private UserRepository repo;

    @Autowired
    private MaterialRepository materialRepo;

    @Autowired
    private QuestionRepository questionRepo;   // ✅ ye missing tha

    // ---------- REGISTER ----------
    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(User user) {
        repo.save(user);
        return "redirect:/login";
    }

    // ---------- LOGIN ----------
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        Model model) {

        User user = repo.findByEmailAndPassword(email, password);

        if (user != null) {
            return "dashboard";
        } else {
            model.addAttribute("error", "Invalid credentials");
            return "login";
        }
    }

    // ---------- DASHBOARD ----------
    @GetMapping("/dashboard")
    public String dashboard() {
        return "dashboard";
    }

    // ---------- TEST (FIXED) ----------
    @GetMapping("/test")
    public String testPage(Model model) {
        model.addAttribute("questions", questionRepo.findAll());
        return "test";
    }

    // ---------- MATERIAL ----------
    @GetMapping("/material")
    public String materialPage(Model model) {
        model.addAttribute("materials", materialRepo.findAll()); // optional
        return "material";
    }
    @PostMapping("/submitTest")
    public String submitTest(@RequestParam Map<String, String> answers, Model model) {

        int score = 0;

        for (String key : answers.keySet()) {
            Long questionId = Long.parseLong(key);
            String selectedAnswer = answers.get(key);

            Question q = questionRepo.findById(questionId).orElse(null);

            if (q != null && q.getAnswer().equals(selectedAnswer)) {
                score++;
            }
        }

        model.addAttribute("score", score);
        return "result";
    }
}