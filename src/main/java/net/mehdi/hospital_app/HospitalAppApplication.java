package net.mehdi.hospital_app;

import lombok.Data;
import net.mehdi.hospital_app.entities.Patient;
import net.mehdi.hospital_app.repository.PatientRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;
import java.util.List;

@SpringBootApplication
public class HospitalAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(HospitalAppApplication.class, args);
	}

	@Bean
	public CommandLineRunner start(PatientRepository patientRepository){

		return args -> {

			Patient p1= new Patient();


			p1.setNom("taleb"); //NoArgConstructor
			p1.setPrenom("mehdi");
			p1.setDateNaissance(new Date());
			p1.setScore(300);
			p1.setMalade(false);

			Patient p2= new Patient(null ,"tal","mehdi",new Date(),1200,false);//AllArgConstructor


			Patient p3 = Patient.builder()  //builder
					.nom("tall")
					.prenom("med")
					.dateNaissance(new Date())
					.score(111)
					.malade(true)
					.build();

			patientRepository.save(p1);
			patientRepository.save(p2);
			patientRepository.save(p3);

			List<Patient> patients=patientRepository.findAll();
			patients.forEach(p->{
				System.out.println(p.toString());
			});
		};
	}

}
