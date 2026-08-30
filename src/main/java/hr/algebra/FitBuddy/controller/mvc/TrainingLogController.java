package hr.algebra.FitBuddy.controller.mvc;

import hr.algebra.FitBuddy.service.TrainingLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;
import java.time.LocalDate;

@Controller
@RequiredArgsConstructor
@RequestMapping("/log")
public class TrainingLogController {

    private final TrainingLogService service;

    @GetMapping
    public String myLog(Principal principal, Model model) {
        model.addAttribute("logs", service.getMyLogs(principal.getName()));
        model.addAttribute("stats", service.getMonthlyStats(principal.getName()));
        return "log/list";
    }

    @PostMapping("/add")
    public String add(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
                      @RequestParam(required = false) String note,
                      Principal principal, RedirectAttributes redirectAttributes) {
        try {
            service.addLog(principal.getName(), date, note);
            redirectAttributes.addFlashAttribute("success", "Training log added");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/log";
    }
}
