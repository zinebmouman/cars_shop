package com.example.demo.controlers;

import com.example.demo.modules.Voiture;
import com.example.demo.Repositories.VoitureRepo;
import com.example.demo.Repositories.ProprietaireRepo;
import jakarta.transaction.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/api/voitures")
@CrossOrigin(origins = "http://localhost:3000")
public class VoitureController {

    @Autowired private VoitureRepo voitureRepo;
    @Autowired private ProprietaireRepo proprietaireRepo;

    @GetMapping
    public Iterable<Voiture> getVoitures() {
        return voitureRepo.findAll();
    }

    @PostMapping
    public Voiture add(@RequestBody Voiture v, @RequestParam(required = false) Long proprietaireId) {
        if (proprietaireId != null) {
            proprietaireRepo.findById(proprietaireId).ifPresent(v::setProprietaire);
        }
        return voitureRepo.save(v);
    }

    @PutMapping("/{id}")
    public Voiture update(@PathVariable Long id, @RequestBody Voiture body) {
        Voiture v = voitureRepo.findById(id).orElseThrow();
        v.setMarque(body.getMarque());
        v.setModele(body.getModele());
        v.setCouleur(body.getCouleur());
        v.setImmatricule(body.getImmatricule());
        v.setAnnee(body.getAnnee());
        v.setPrix(body.getPrix());
        if (body.getProprietaire() != null) v.setProprietaire(body.getProprietaire());
        return voitureRepo.save(v); // << pas de DTO, on renvoie l'entité
    }

    @GetMapping("/{id}")
    public Voiture getOne(@PathVariable Long id) {
        return voitureRepo.findById(id).orElseThrow();
    }


    @DeleteMapping("/{id}")
    public void delete(@PathVariable long id) {
        voitureRepo.deleteById(id);
    }
}
