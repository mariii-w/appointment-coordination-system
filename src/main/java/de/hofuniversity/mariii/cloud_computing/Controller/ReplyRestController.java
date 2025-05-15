package de.hofuniversity.mariii.cloud_computing.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import de.hofuniversity.mariii.cloud_computing.Model.Appointment;
import de.hofuniversity.mariii.cloud_computing.Model.Reply;
import de.hofuniversity.mariii.cloud_computing.Repository.AppointmentRepository;
import de.hofuniversity.mariii.cloud_computing.Repository.ReplyRepository;

@RestController
@RequestMapping("/api/replies")
public class ReplyRestController {

    @Autowired
    private ReplyRepository replyRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    // Get all replies
    @GetMapping
    public List<Reply> getAllReplies() {
        return replyRepository.findAll();
    }

    // Get all replies for a specific appointment
    @GetMapping("/appointment/{appointmentId}")
    public List<Reply> getRepliesByAppointment(@PathVariable Long appointmentId) {
        return replyRepository.findByAppointmentId(appointmentId);
    }

    // Create a new reply via REST API with appointment validation
    @PostMapping
    public ResponseEntity<?> createReply(@RequestBody Reply reply) {
        if (reply.getAppointment() == null || reply.getAppointment().getId() == null) {
            return ResponseEntity.badRequest().body("Appointment must be specified");
        }

        Optional<Appointment> appointment = appointmentRepository.findById(reply.getAppointment().getId());
        if (appointment.isEmpty()) {
            return ResponseEntity.badRequest().body("Appointment not found");
        }

        reply.setAppointment(appointment.get());
        Reply savedReply = replyRepository.save(reply);

        return ResponseEntity.ok(savedReply);
    }
}
