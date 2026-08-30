package hr.algebra.FitBuddy.controller.mvc;

import hr.algebra.FitBuddy.service.ScheduleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class ScheduleController {

    private final ScheduleService service;

    @GetMapping("/schedule")
    private String schedule(Model model) {
        model.addAttribute("sessions", service.getAllSessions());
        return "schedule/schedule";
    }
}
