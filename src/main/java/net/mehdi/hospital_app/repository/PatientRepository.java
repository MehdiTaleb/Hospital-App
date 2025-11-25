package net.mehdi.hospital_app.repository;

import net.mehdi.hospital_app.entities.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}
