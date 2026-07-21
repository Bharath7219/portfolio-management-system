package com.bharath.portfolio.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.bharath.portfolio.service.ContactService;

@Controller
public class DashboardController {

    private final ContactService contactService;

    public DashboardController(ContactService contactService) {
        this.contactService = contactService;
    }

    @GetMapping("/admin/dashboard")
    public String dashboard(Model model) {

        model.addAttribute("totalContacts",
                contactService.getAllContacts().size());

        return "dashboard";
    }
}