package ma.fsr.soa.consultationsserviceapi.web;

import ma.fsr.soa.cabinetrepo.model.Consultation;
import ma.fsr.soa.consultationsserviceapi.service.ConsultationService;
import ma.fsr.soa.consultationsserviceapi.web.dto.ConsultationRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/internal/api/v1/consultations")
public class ConsultationController {

    @Autowired
    private ConsultationService consultationService;

    @PostMapping
    public Consultation create(@RequestBody ConsultationRequest request) throws Exception {
        return consultationService.create(
                request.getIdRendezVous(),
                request.getDateConsultation(),
                request.getRapport()
        );
    }

    @GetMapping
    public List<Consultation> list() {
        return consultationService.list();
    }
}