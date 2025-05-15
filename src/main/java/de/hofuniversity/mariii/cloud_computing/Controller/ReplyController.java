package de.hofuniversity.mariii.cloud_computing.Controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import de.hofuniversity.mariii.cloud_computing.Model.Appointment;
import de.hofuniversity.mariii.cloud_computing.Model.Reply;
import de.hofuniversity.mariii.cloud_computing.Repository.AppointmentRepository;
import de.hofuniversity.mariii.cloud_computing.Repository.ReplyRepository;

@Controller
@RequestMapping("/appointments")
public class ReplyController {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private ReplyRepository replyRepository;

    @InitBinder
    public void initBinder(WebDataBinder binder) {
        binder.setDisallowedFields("_selectedOptions", "id", "version");
    }
    

    // Show the reply form
    @GetMapping("/{id}/reply")
    public String showReplyForm(@PathVariable Long id, Model model) {
        Optional<Appointment> appointment = appointmentRepository.findById(id);
        if (appointment.isPresent()) {
            model.addAttribute("appointment", appointment.get());
            model.addAttribute("reply", new Reply());
            return "reply";
        } else {
            return "error";
        }
    }
    @PostMapping("/{id}/reply")
    public String submitReply(@PathVariable Long id, @ModelAttribute("reply") Reply reply,
                              BindingResult bindingResult, Model model) {
        try {
            System.out.println("POST /reply called");
            if (bindingResult.hasErrors()) {
                System.out.println("Binding errors: " + bindingResult.getAllErrors());
                Optional<Appointment> appointment = appointmentRepository.findById(id);
                appointment.ifPresent(a -> model.addAttribute("appointment", a));
                return "reply";
            }
    
            Optional<Appointment> appointment = appointmentRepository.findById(id);
            if (appointment.isPresent()) {
                reply.setAppointment(appointment.get());
                replyRepository.save(reply);
                return "redirect:/appointments/" + id + "/results";
            } else {
                return "error";
            }
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("errorMessage", e.getMessage());
            return "error";  // or a dedicated error page with message
        }
    }
    

    // Show results
    @GetMapping("/{id}/results")
    public String showResults(@PathVariable Long id, Model model) {
        Optional<Appointment> appointment = appointmentRepository.findById(id);
        if (appointment.isPresent()) {
            model.addAttribute("appointment", appointment.get());
            model.addAttribute("replies", replyRepository.findByAppointmentId(id));
            return "results";
        } else {
            return "error";
        }
    }
}
