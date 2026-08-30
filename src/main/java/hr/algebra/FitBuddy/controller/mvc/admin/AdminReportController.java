package hr.algebra.FitBuddy.controller.mvc.admin;

import hr.algebra.FitBuddy.dto.ReportRowDTO;
import hr.algebra.FitBuddy.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin/report")
public class AdminReportController {

    private final ReportService service;

    @GetMapping
    public String report(@RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from, @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to, Model model) {
        if (from != null && to != null) {
            LocalDateTime fromDt = from.atStartOfDay();
            LocalDateTime toDt = to.atTime(23, 59, 59);

            List<ReportRowDTO> rows = service.generateReport(fromDt, toDt);
            model.addAttribute("rows", rows);
            model.addAttribute("total", service.totalRevenue(rows));
            model.addAttribute("from", from);
            model.addAttribute("to", to);
        }

        return "admin/report";
    }

}
