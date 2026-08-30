package hr.algebra.FitBuddy.controller.mvc.admin;

import hr.algebra.FitBuddy.repository.LoginAuditRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin/login-history")
public class AdminLoginAuditController {

    private final LoginAuditRepository repository;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("audits", repository.findAllByOrderByLoginTimeDesc());
        return "admin/login-history";
    }
}
