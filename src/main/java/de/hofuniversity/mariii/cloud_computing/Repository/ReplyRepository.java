package de.hofuniversity.mariii.cloud_computing.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import de.hofuniversity.mariii.cloud_computing.Model.Reply;


public interface ReplyRepository extends JpaRepository<Reply, Long> {
    List<Reply> findByAppointmentId(Long appointmentId);

    @Query("SELECT DISTINCT r FROM Reply r LEFT JOIN FETCH r.selectedOptions WHERE r.appointment.id = :appointmentId")
    List<Reply> findByAppointmentIdWithSelectedOptions(@Param("appointmentId") Long appointmentId);

}