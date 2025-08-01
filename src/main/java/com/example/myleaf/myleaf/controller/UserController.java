package com.example.myleaf.myleaf.controller;

import com.example.myleaf.myleaf.entity.User1;
import com.example.myleaf.myleaf.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UserController {
    @Autowired
    private UserService userService;

    //1. homepage
    // shko  dhe ngarko skedarin index.html nga folder temlate

    @GetMapping("/")
    public String home(){
        return "index";
    }
    //2.Listo users

    @GetMapping("/users")
    public String listUsers(Model model){
        model.addAttribute("users", userService.findAll());
        return "users";
    }

    //3.View user deatils
    @GetMapping("/users/{id}")
    public String viewUser(@PathVariable Long id, Model model){
        model.addAttribute("user", userService.findById(id));
        return "user-details";
    }

    //4.Show form for new user

    @GetMapping("/users/new")
    public String showCreateForm(Model model){
        model.addAttribute("user", new User1());
        return "user-form";
    }

    //5.save new user
    @PostMapping("/users")
    public String saveUser (@ModelAttribute("user") User1 user){
        userService.save(user);
        return "redirect:usres";
    }

    //6.show form

    @GetMapping("/users/edit{id}")
    public String showEditForm(@PathVariable Long id, Model model){
        model.addAttribute("user", userService.findById(id));
        return "user-form";

    }
    //7.update user

    @PostMapping("/users/update")
    public String updateUser(@ModelAttribute("user") User1 user){
        userService.save(user);
        return "redirect:/users";
    }

    //8.delete user
    @GetMapping("/users/delete/{id}")
    public String deleteUser(@PathVariable User1 id){
        userService.delete(id);
        return "ridirect:/users";
    }
}