package de.hofuniversity.mariii.cloud_computing.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import de.hofuniversity.mariii.cloud_computing.Model.Appointment;
import de.hofuniversity.mariii.cloud_computing.Repository.AppointmentRepository;

@Controller
public class HomeController {

    @Autowired
    private AppointmentRepository repository;

    @GetMapping("/")
    public String showForm(Model model) {
        model.addAttribute("appointment", new Appointment());
        return "index";
    }

    @PostMapping("/appointments")
    public String submitForm(@ModelAttribute Appointment appointment) {
        repository.save(appointment);
        return "redirect:/"; 
    }
}
