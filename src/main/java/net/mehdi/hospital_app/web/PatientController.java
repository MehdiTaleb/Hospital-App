package net.mehdi.hospital_app.web;


import net.mehdi.hospital_app.entities.Patient;
import net.mehdi.hospital_app.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


import java.util.List;


@Controller
public class PatientController {

    @Autowired
    private PatientRepository patientRepository;

    @GetMapping("/patients")
    public String patients(Model model) {
        List<Patient> patients = patientRepository.findAll();
        model.addAttribute("patientsList",patients);
        return "patients";   // → src/main/resources/templates/patients.html
    }
    @GetMapping("/deletePatient")
    public String deletePatient(@RequestParam Long id) {
        patientRepository.deleteById(id);
        return "redirect:/patients";
    }

}
