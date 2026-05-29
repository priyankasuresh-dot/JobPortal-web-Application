package com.jobportal.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import model.User;
import service.UserService;

@Controller
public class UserController {

    @Autowired
    private UserService service;

    // ✅ OPEN REGISTER PAGE
    @RequestMapping("/register")
    public String openRegister() {
        return "register";
    }

    // ✅ OPEN LOGIN PAGE
    @RequestMapping("/login")
    public String openLogin() {
        return "login";
    }

    // ✅ REGISTER USER
    @RequestMapping(value="/registerUser", method=RequestMethod.POST)
    public String register(@RequestParam("name") String name,
                           @RequestParam("email") String email,
                           @RequestParam("password") String password,
                           Model model) {

        User user = new User();

        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);

        boolean status = service.register(user);

        if(status) {
            return "login";
        } else {
            model.addAttribute("msg", "Registration failed");
            return "register";
        }
    }

    // ✅ LOGIN USER
    @RequestMapping(value="/loginUser", method=RequestMethod.POST)
    public String login(@RequestParam("email") String email,
                        @RequestParam("password") String password,
                        HttpServletRequest request,
                        Model model) {

        User user = service.login(email, password);

        if(user != null) {

            HttpSession session = request.getSession();
            session.setAttribute("userId", user.getId());

            return "redirect:/viewJobs";
        }

        model.addAttribute("msg", "Invalid email or password");

        return "login";
    }
}