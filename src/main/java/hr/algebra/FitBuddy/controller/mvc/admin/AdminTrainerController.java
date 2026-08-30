package hr.algebra.FitBuddy.controller.mvc.admin;

import hr.algebra.FitBuddy.model.Trainer;
import hr.algebra.FitBuddy.service.TrainerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin/trainers")
public class AdminTrainerController {

    private final TrainerService service;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("trainers", service.getAllTrainers());
        return "admin/trainers/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("trainer", new Trainer());
        return "admin/trainers/form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("trainer", service.getTrainer(id));
        return "admin/trainers/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Trainer trainer) {
        service.save(trainer);
        return "redirect:/admin/trainers";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        try {
            service.delete(id);
            ra.addFlashAttribute("success", "Trainer deleted.");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Cannot delete: this trainer is used by existing sessions.");
        }
        return "redirect:/admin/trainers";
    }
}
