package hr.algebra.FitBuddy.controller.mvc;

import hr.algebra.FitBuddy.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;

@Controller
@RequiredArgsConstructor
@RequestMapping("/reservations")
public class ReservationController {

    private final ReservationService service;

    @GetMapping
    public String myReservations(Principal principal, Model model) {
        model.addAttribute("reservations", service.getMyReservations(principal.getName()));
        return "reservations/list";
    }

    @PostMapping("/book/{sessionId}")
    public String book(@PathVariable Long sessionId, Principal principal, RedirectAttributes redirectAttributes) {
        try {
            service.book(sessionId, principal.getName());
            redirectAttributes.addFlashAttribute("success", "Session booked successfully");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/reservations";
    }

    @PostMapping("/cancel/{id}")
    public String cancel(@PathVariable Long id, Principal principal, RedirectAttributes redirectAttributes) {
        try {
            service.cancel(id, principal.getName());
            redirectAttributes.addFlashAttribute("success", "Reservation cancelled");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/reservations";
    }
}
