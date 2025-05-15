package de.hofuniversity.mariii.cloud_computing.Controller;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import de.hofuniversity.mariii.cloud_computing.Model.Appointment;
import de.hofuniversity.mariii.cloud_computing.Repository.AppointmentRepository;

@Controller
@RequestMapping("/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentRepository repository;

    // Show create form
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("appointment", new Appointment());
        return "create";
    }

    // Handle form submission
    @PostMapping
    public String createAppointment(@ModelAttribute Appointment appointment) {
        repository.save(appointment);
        return "redirect:/appointments/new?success";
    }
}


