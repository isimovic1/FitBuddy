package hr.algebra.FitBuddy.controller.mvc.admin;

import hr.algebra.FitBuddy.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin/members")
public class AdminMemberController {

    private final UserService service;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("members", service.getAllMembers());
        return "admin/members/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        return "admin/members/form";
    }

    @PostMapping("/save")
    public String save(@RequestParam String username, @RequestParam String email, @RequestParam String password, RedirectAttributes ra) {
        try {
            service.createMember(username, email, password);
            ra.addFlashAttribute("success", "Member has been created.");
        } catch (Exception e) {
            ra.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/admin/members";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        try {
            service.delete(id);
            ra.addFlashAttribute("success", "Member deleted.");
        } catch (Exception e) {
            ra.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/admin/members";
    }
}
