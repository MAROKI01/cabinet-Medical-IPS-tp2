package ma.fsr.soa.medecinserviceapi.web;

import ma.fsr.soa.cabinetrepo.model.Medecin;
import ma.fsr.soa.medecinserviceapi.service.MedecinService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/internal/api/v1/medecins")
public class MedecinController {

    private final MedecinService medecinService;

    @Autowired
    public MedecinController(MedecinService medecinService) {
        this.medecinService = medecinService;
    }

    @GetMapping
    public List<Medecin> getAll() {
        return medecinService.getAllMedecins();
    }

    @GetMapping("/{id}")
    public Medecin getOne(@PathVariable Long id) {
        return medecinService.getMedecin(id);
    }

    @PostMapping
    public Medecin create(@RequestBody Medecin medecin) {
        return medecinService.saveMedecin(medecin);
    }

    @PutMapping("/{id}")
    public Medecin update(@PathVariable Long id, @RequestBody Medecin medecin) {
        return medecinService.updateMedecin(id, medecin);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        medecinService.deleteMedecin(id);
    }
}