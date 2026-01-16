package ma.fsr.soa.consultationsserviceapi.web.dto;

import java.time.LocalDate;

public class ConsultationRequest {
    private Long idRendezVous;
    private LocalDate dateConsultation;
    private String rapport;

    // Standard Getters and Setters
    public Long getIdRendezVous() { return idRendezVous; }
    public void setIdRendezVous(Long idRendezVous) { this.idRendezVous = idRendezVous; }

    public LocalDate getDateConsultation() { return dateConsultation; }
    public void setDateConsultation(LocalDate dateConsultation) { this.dateConsultation = dateConsultation; }

    public String getRapport() { return rapport; }
    public void setRapport(String rapport) { this.rapport = rapport; }
}