package ma.fsr.soa.medecinserviceapi.service;

import ma.fsr.soa.cabinetrepo.model.Medecin;
import ma.fsr.soa.cabinetrepo.repository.MedecinRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MedecinService {
    private final MedecinRepository medecinRepository;

    public MedecinService(MedecinRepository medecinRepository) {
        this.medecinRepository = medecinRepository;
    }

    public Medecin getMedecin(Long id) {
        return medecinRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Médecin introuvable: id = " + id));
    }

    public List<Medecin> getAllMedecins() {
        return medecinRepository.findAll();
    }

    /**
     * Creates a new doctor after validating business rules.
     */
    public Medecin saveMedecin(Medecin medecin) {
        validateMedecin(medecin);
        return medecinRepository.save(medecin);
    }

    /**
     * Updates an existing doctor.
     * Ensures the ID exists and the new data respects business rules.
     */
    public Medecin updateMedecin(Long id, Medecin medecinDetails) {
        // 1. Check if the doctor exists
        Medecin existingMedecin = medecinRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Médecin introuvable: id = " + id));

        // 2. Validate the new details before applying them
        validateMedecin(medecinDetails);

        // 3. Update the existing entity
        existingMedecin.setNom(medecinDetails.getNom());
        existingMedecin.setEmail(medecinDetails.getEmail());
        existingMedecin.setSpecialite(medecinDetails.getSpecialite());

        return medecinRepository.save(existingMedecin);
    }

    public void deleteMedecin(Long id) {
        if (!medecinRepository.existsById(id)) {
            throw new RuntimeException("Médecin introuvable: id = " + id);
        }
        medecinRepository.deleteById(id);
    }

    /**
     * Centralized validation for Doctor business rules.
     * Requirements: Name, Email (valid format), and Specialty are mandatory.
     */
    private void validateMedecin(Medecin medecin) {
        if (medecin.getNom() == null || medecin.getNom().isEmpty()) {
            throw new RuntimeException("Le nom du médecin est obligatoire.");
        }
        if (medecin.getEmail() == null || medecin.getEmail().isEmpty()) {
            throw new RuntimeException("L'email du médecin est obligatoire.");
        }
        if (!medecin.getEmail().contains("@")) {
            throw new RuntimeException("Email du médecin invalide.");
        }
        if (medecin.getSpecialite() == null || medecin.getSpecialite().isEmpty()) {
            throw new RuntimeException("La spécialité du médecin est obligatoire.");
        }
    }
}