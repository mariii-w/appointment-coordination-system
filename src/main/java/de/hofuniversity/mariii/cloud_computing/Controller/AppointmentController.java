package de.hofuniversity.mariii.cloud_computing;

import de.hofuniversity.mariii.cloud_computing.Model.Appointment;
import de.hofuniversity.mariii.cloud_computing.Repository.AppointmentRepository;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentRepository appointmentRepository;

    public AppointmentController(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    // Create a new appointment coordination
    @PostMapping
    public ResponseEntity<Appointment> createAppointment(@RequestBody Appointment appointment) {
        // Validate 1-3 options are set 
        if (appointment.getOption1() == null || 
           (appointment.getOption2() == null && appointment.getOption3() != null)) {
            return ResponseEntity.badRequest().build();
        }

        appointment.setId(UUID.randomUUID());
        Appointment saved = appointmentRepository.save(appointment);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // Get appointment coordination details by ID
    @GetMapping("/{id}")
    public ResponseEntity<Appointment> getAppointment(@PathVariable UUID id) {
        return appointmentRepository.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    // List all appointments
    @GetMapping
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }
}

