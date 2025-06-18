package de.hofuniversity.mariii.cloud_computing.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import de.hofuniversity.mariii.cloud_computing.Model.Appointment;
import de.hofuniversity.mariii.cloud_computing.Repository.AppointmentRepository;
import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentRepository repository;

    @GetMapping("/new")
    public String showCreateForm(Model model, @RequestParam(required = false) Long id, HttpServletRequest request) {
        model.addAttribute("appointment", new Appointment());

        if (id != null) {
           
            String scheme = request.getScheme(); 
            String serverName = request.getServerName(); 
            int serverPort = request.getServerPort(); 

            String baseUrl = scheme + "://" + serverName;
            if ((scheme.equals("http") && serverPort != 80) || (scheme.equals("https") && serverPort != 443)) {
                baseUrl += ":" + serverPort;
            }

            model.addAttribute("baseUrl", baseUrl);
            model.addAttribute("replyLink", "/appointments/" + id + "/reply");
        }

        return "create";
    }

    @PostMapping
    public String createAppointment(@ModelAttribute Appointment appointment) {
        Appointment saved = repository.save(appointment);
        return "redirect:/appointments/new?id=" + saved.getId(); // Pass ID to generate reply URL
    }
}
