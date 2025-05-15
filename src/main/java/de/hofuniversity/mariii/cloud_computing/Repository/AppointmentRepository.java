package de.hofuniversity.mariii.cloud_computing.Repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import de.hofuniversity.mariii.cloud_computing.Model.Appointment;

public interface AppointmentRepository extends JpaRepository<Appointment, UUID> {
}
