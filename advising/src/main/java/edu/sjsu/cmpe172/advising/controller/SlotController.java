package edu.sjsu.cmpe172.advising.controller;

import edu.sjsu.cmpe172.advising.service.AppointmentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Page Controller for the available slots page.
 * GET /slots → slots.html
 */
@Controller
public class SlotController {

    private final AppointmentService service;

    public SlotController(AppointmentService service) {
        this.service = service;
    }

    /** GET /slots → list all open slots */
    @GetMapping("/slots")
    public String viewSlots(Model model) {
        model.addAttribute("slots", service.getAvailableSlots());
        return "slots";
    }
}
