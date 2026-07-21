package com.bharath.portfolio.controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.bharath.portfolio.model.Contact;
import com.bharath.portfolio.service.ContactService;

@Controller
public class ContactController {

    @Autowired
    private ContactService contactService;

    @GetMapping("/contact")
    public String contact(Model model) {

        model.addAttribute("contact", new Contact());

        return "contact";
    }

    @PostMapping("/saveContact")
    public String saveContact(Contact contact) {

        contactService.saveContact(contact);

        return "redirect:/contact?success";
    }
    @GetMapping("/admin/contacts")
    public String viewContacts(Model model) {

        model.addAttribute("contacts", contactService.getAllContacts());

        return "contacts";
    }
    @GetMapping("/deleteContact/{id}")
    public String deleteContact(@PathVariable Long id) {

        contactService.deleteContact(id);

        return "redirect:/admin/contacts";
    }
    @GetMapping("/editContact/{id}")
    public String editContact(@PathVariable Long id, Model model) {

        Contact contact = contactService.getContactById(id);

        model.addAttribute("contact", contact);

        return "edit-contact";
    }
    @PostMapping("/updateContact")
    public String updateContact(Contact contact) {

        contactService.updateContact(contact);

        return "redirect:/admin/contacts";
    }
    @GetMapping("/admin/search")
    public String searchContacts(@RequestParam String keyword, Model model) {

        model.addAttribute("contacts",
                contactService.searchContacts(keyword));

        return "contacts";
    }

}