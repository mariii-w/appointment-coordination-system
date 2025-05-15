package de.hofuniversity.mariii.cloud_computing.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import de.hofuniversity.mariii.cloud_computing.Model.Reply;


public interface ReplyRepository extends JpaRepository<Reply, Long> {
    List<Reply> findByAppointmentId(Long appointmentId);
}