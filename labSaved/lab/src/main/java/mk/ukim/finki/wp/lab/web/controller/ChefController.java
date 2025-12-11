// src/main/java/mk/ukim/finki/wp/lab/web/controller/ChefController.java
package mk.ukim.finki.wp.lab.web.controller;

import mk.ukim.finki.wp.lab.model.Chef;
import mk.ukim.finki.wp.lab.model.Gender;
import mk.ukim.finki.wp.lab.service.ChefService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/chefs")
public class ChefController {

    private final ChefService chefService;

    public ChefController(ChefService chefService) {
        this.chefService = chefService;
    }

    @GetMapping
    public String listChefs(Model model) {
        model.addAttribute("chefs", chefService.listChefs());
        return "chefs";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("chef", new Chef());
        model.addAttribute("genders", Gender.values());
        return "chef-form";
    }


    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Chef chef = chefService.findById(id);
        model.addAttribute("chef", chef);
        model.addAttribute("genders", Gender.values());
        return "chef-form";
    }

    @PostMapping("/save")
    public String saveChef(@ModelAttribute Chef chef) {
        if (chef.getId() == null) {
            chefService.create(
                    chef.getFirstName(),
                    chef.getLastName(),
                    chef.getBio(),
                    chef.getGender()
            );
        } else {
            chefService.update(
                    chef.getId(),
                    chef.getFirstName(),
                    chef.getLastName(),
                    chef.getBio(),
                    chef.getGender()
            );
        }
        return "redirect:/chefs";
    }

    @PostMapping("/delete/{id}")
    public String deleteChef(@PathVariable Long id) {
        chefService.delete(id);
        return "redirect:/chefs";
    }
}
