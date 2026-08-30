package hr.algebra.FitBuddy.controller.mvc;

import hr.algebra.FitBuddy.service.TrainerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@RequestMapping("/trainers")
public class TrainerController {

    private final TrainerService service;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("trainers", service.getAllTrainers());
        return "trainers/list";
    }

    @GetMapping("/{id}")
    public String details(@PathVariable Long id, Model model) {
        model.addAttribute("trainer", service.getTrainer(id));
        return "trainers/details";
    }

}
