package hr.algebra.FitBuddy.controller.mvc.admin;

import hr.algebra.FitBuddy.model.TrainingType;
import hr.algebra.FitBuddy.service.TrainingTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin/training-types")
public class AdminTrainingTypeController {

    private final TrainingTypeService service;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("types", service.getAll());
        return "admin/training-types/list";
    }

    @GetMapping("/new")
    public String createFrom(Model model) {
        model.addAttribute("type", new TrainingType());
        return "admin/training-types/form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("type", service.get(id));
        return "admin/training-types/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute TrainingType trainingType) {
        service.save(trainingType);
        return "redirect:/admin/training-types";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        try {
            service.delete(id);
            ra.addFlashAttribute("success", "Training type deleted.");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Cannot delete: this training type is used by existing sessions.");
        }
        return "redirect:/admin/training-types";
    }
}
