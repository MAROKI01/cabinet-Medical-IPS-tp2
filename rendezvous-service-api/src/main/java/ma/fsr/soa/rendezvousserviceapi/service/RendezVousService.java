package ma.fsr.soa.rendezvousserviceapi.service;

import ma.fsr.soa.cabinetrepo.model.Medecin;
import ma.fsr.soa.cabinetrepo.model.Patient;
import ma.fsr.soa.cabinetrepo.model.RendezVous;
import ma.fsr.soa.cabinetrepo.repository.MedecinRepository;
import ma.fsr.soa.cabinetrepo.repository.PatientRepository;
import ma.fsr.soa.cabinetrepo.repository.RendezVousRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@Service
public class RendezVousService {

    @Autowired
    private RendezVousRepository rendezVousRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private MedecinRepository medecinRepository;

    // Allowed statuses as per the image
    private final List<String> ALLOWED_STATUSES = Arrays.asList("PLANIFIE", "ANNULE", "TERMINE");

    public RendezVous create(Long idPatient, Long idMedecin, LocalDate dateRDV) throws Exception {

        // Rule: Date must be in the future
        if (dateRDV.isBefore(LocalDate.now())) {
            throw new Exception("La date du rendez-vous doit être future.");
        }

        Patient patient = patientRepository.findById(idPatient).orElse(null);
        Medecin medecin = medecinRepository.findById(idMedecin).orElse(null);

        // Rule: Patient must exist
        if (patient == null) {
            throw new Exception("Patient introuvable.");
        }

        // Rule: Doctor must exist
        if (medecin == null) {
            throw new Exception("Médecin introuvable");
        }

        // Rule: Default status is "PLANIFIE"
        RendezVous rendezVous = new RendezVous(null, dateRDV, "PLANIFIE", patient, medecin);

        return rendezVousRepository.save(rendezVous);
    }

    public RendezVous updateStatus(Long idRDV, String newStatus) throws Exception {
        RendezVous rdv = rendezVousRepository.findById(idRDV)
                .orElseThrow(() -> new Exception("Rendez-vous introuvable."));

        // Rule: Validate allowed statuses
        if (!ALLOWED_STATUSES.contains(newStatus)) {
            throw new Exception("Statut invalide. Valeurs possibles : PLANIFIE, ANNULE, TERMINE.");
        }

        rdv.setStatut(newStatus);
        return rendezVousRepository.save(rdv);
    }

    public List<RendezVous> list() {
        return rendezVousRepository.findAll();
    }
}