package ma.fsr.soa.patientserviceapi.service;

import ma.fsr.soa.cabinetrepo.model.Patient;
import ma.fsr.soa.cabinetrepo.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class PatientService {
    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    //Enregistrer un patient
    public Patient savePatient(Patient patient) {

        if (patient.getNom() == null || patient.getNom().trim().isEmpty()){
            throw new RuntimeException("Le nom du patient est obligatoire.");
        }

        if (patient.getTelephone() == null || patient.getTelephone().trim().isEmpty()){
            throw new RuntimeException("Le téléphone du patient est obligatoire");
        }

        if (patient.getDateNaissance() != null && patient.getDateNaissance().isAfter(LocalDate.now())){
            throw new RuntimeException("La date de naissance ne peut pas être future");
        }
        return patientRepository.save(patient);
    }

    //Chercher un patient
    public Patient getPatient(Long id) {
        return patientRepository.findById(id).
                orElseThrow(()-> new RuntimeException("Patient introuvable: id = " + id)) ;
    }

    // Supprimer un patient
    public void deletePatient(Long id) {
        if (!patientRepository.existsById(id)) {
            throw new RuntimeException("Patient introuvable: id = " + id);
        }
        patientRepository.deleteById(id);
    }

    // Lister tous les patients
    public List<Patient> getAllPatient(){
        return patientRepository.findAll();
    }

    // Modifier le patient
    public Patient updatePatient(Long id, Patient patientData) {
        Patient existingPatient = getPatient(id);

        existingPatient.setNom(patientData.getNom());
        existingPatient.setTelephone(patientData.getTelephone());
        existingPatient.setDateNaissance(patientData.getDateNaissance());

        return savePatient(existingPatient);
    }

}
