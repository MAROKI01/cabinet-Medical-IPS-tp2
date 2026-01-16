package ma.fsr.soa.consultationsserviceapi.service;

import ma.fsr.soa.cabinetrepo.model.Consultation;
import ma.fsr.soa.cabinetrepo.model.RendezVous;
import ma.fsr.soa.cabinetrepo.repository.ConsultationRepository;
import ma.fsr.soa.cabinetrepo.repository.RendezVousRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ConsultationService {

//    @Autowired
    private ConsultationRepository consultationRepository;

//    @Autowired
    private RendezVousRepository rendezVousRepository;

    /**
     * Creates a medical consultation based on the business rules.
     */
    public Consultation create(Long idRendezVous, LocalDate dateConsultation, String rapport) throws Exception {

        // Rule 1: The appointment must exist
        RendezVous rdv = rendezVousRepository.findById(idRendezVous)
                .orElseThrow(() -> new Exception("Rendez-vous introuvable."));

        // Rule 2: Consultation date is mandatory
        if (dateConsultation == null) {
            throw new Exception("La date de consultation est obligatoire.");
        }

        // Rule 3: Consultation date must be >= Appointment date
        if (dateConsultation.isBefore(rdv.getDateRdv())) {
            throw new Exception("Date de consultation invalide.");
        }

        // Rule 4: Report is mandatory and must be at least 10 characters
        if (rapport == null || rapport.trim().length() < 10) {
            throw new Exception("Rapport de consultation insuffisant.");
        }

        // Creating and saving the consultation
        Consultation consultation = new Consultation();
        consultation.setDateConsultation(dateConsultation);
        consultation.setRapport(rapport);
        consultation.setRendezVous(rdv);

        return consultationRepository.save(consultation);
    }

    public List<Consultation> list() {
        return consultationRepository.findAll();
    }
}