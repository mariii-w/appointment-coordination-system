package de.hofuniversity.mariii.cloud_computing.Controller;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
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
            return "error";  
        }
    }
    

    @GetMapping("/{id}/results")
public String showResults(@PathVariable Long id, Model model) {
    Appointment appointment = appointmentRepository.findById(id).orElse(null);
    if (appointment == null) {
        return "error";
    }

    // Define your desired date-time format
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    // Parse and format option1
    String formattedOption1 = formatDateTimeString(appointment.getOption1(), formatter);
    String formattedOption2 = formatDateTimeString(appointment.getOption2(), formatter);
    String formattedOption3 = formatDateTimeString(appointment.getOption3(), formatter);

    model.addAttribute("appointment", appointment);
    model.addAttribute("formattedOption1", formattedOption1);
    model.addAttribute("formattedOption2", formattedOption2);
    model.addAttribute("formattedOption3", formattedOption3);

    List<Reply> replies = replyRepository.findByAppointmentIdWithSelectedOptions(id);

    int count1 = 0, count2 = 0, count3 = 0;

    for (Reply reply : replies) {
        for (String selected : reply.getSelectedOptions()) {
            if (selected.equals(appointment.getOption1())) {
                count1++;
            } else if (selected.equals(appointment.getOption2())) {
                count2++;
            } else if (selected.equals(appointment.getOption3())) {
                count3++;
            }
        }
    }

    int totalVotes = count1 + count2 + count3;

    double percent1 = totalVotes > 0 ? (count1 * 100.0 / totalVotes) : 0;
    double percent2 = totalVotes > 0 ? (count2 * 100.0 / totalVotes) : 0;
    double percent3 = totalVotes > 0 ? (count3 * 100.0 / totalVotes) : 0;

    double maxPercent = Math.max(percent1, Math.max(percent2, percent3));

    model.addAttribute("count1", count1);
    model.addAttribute("count2", count2);
    model.addAttribute("count3", count3);

    model.addAttribute("percent1", percent1);
    model.addAttribute("percent2", percent2);
    model.addAttribute("percent3", percent3);

    model.addAttribute("maxPercent", maxPercent);

    return "results";
}

private String formatDateTimeString(String isoDateTime, DateTimeFormatter formatter) {
    try {
        LocalDateTime dateTime = LocalDateTime.parse(isoDateTime);
        return dateTime.format(formatter);
    } catch (Exception e) {
        return isoDateTime != null ? isoDateTime : "";
    }
}    

}
