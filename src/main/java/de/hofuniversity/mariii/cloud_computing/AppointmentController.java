package de.hofuniversity.mariii.cloud_computing;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.stereotype.Controller;

@Controller
public class AppointmentController {

    @GetMapping("/")
    public String home() {
        return "index";
    }
}

