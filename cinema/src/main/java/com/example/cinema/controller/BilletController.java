package com.example.cinema.controller;

import com.example.cinema.entity.Billet;
import com.example.cinema.entity.Seance;
import com.example.cinema.service.BilletService;
import com.example.cinema.service.SeanceService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/billets")
public class BilletController {

    private final BilletService billetService;
    private final SeanceService seanceService;

    public BilletController(BilletService billetService, SeanceService seanceService) {
        this.billetService = billetService;
        this.seanceService = seanceService;
    }

    @GetMapping
    public String listBillets(Model model) {
        model.addAttribute("billets", billetService.getAllBillets());
        return "billets/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("billet", new Billet());
        model.addAttribute("seances", seanceService.getAllSeances());
        return "billets/form";
    }

    @PostMapping("/save")
    public String saveBillet(@Valid @ModelAttribute("billet") Billet billet,
                             BindingResult result,
                             @RequestParam("seance") Long seanceId,
                             Model model) {

        if (result.hasErrors()) {
            model.addAttribute("seances", seanceService.getAllSeances());
            return "billets/form";
        }

        Seance seance = seanceService.getSeanceById(seanceId);
        billet.setSeance(seance);

        billetService.saveBillet(billet);
        return "redirect:/billets";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Billet billet = billetService.getBilletById(id);

        model.addAttribute("billet", billet);
        model.addAttribute("seances", seanceService.getAllSeances());
        return "billets/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteBillet(@PathVariable Long id) {
        billetService.deleteBillet(id);
        return "redirect:/billets";
    }
}