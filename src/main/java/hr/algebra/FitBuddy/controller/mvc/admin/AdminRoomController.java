package hr.algebra.FitBuddy.controller.mvc.admin;

import hr.algebra.FitBuddy.model.Room;
import hr.algebra.FitBuddy.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin/rooms")
public class AdminRoomController {

    private final RoomService service;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("rooms", service.getAll());
        return "admin/rooms/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("room", new Room());
        return "admin/rooms/form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("room", service.get(id));
        return "admin/rooms/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Room room) {
        service.save(room);
        return "redirect:/admin/rooms";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        try {
            service.delete(id);
            ra.addFlashAttribute("success", "Room deleted.");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Cannot delete: this room is used by existing sessions.");
        }
        return "redirect:/admin/rooms";
    }
}
