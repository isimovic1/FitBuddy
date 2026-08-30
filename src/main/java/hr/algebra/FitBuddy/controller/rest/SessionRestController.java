package hr.algebra.FitBuddy.controller.rest;

import hr.algebra.FitBuddy.model.Session;
import hr.algebra.FitBuddy.service.ScheduleService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/sessions")
@RequiredArgsConstructor
public class SessionRestController {

    private final ScheduleService service;

    @GetMapping
    public List<Session> getAllSessions() {
        return service.getAllSessions();
    }
}
