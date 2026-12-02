package com.example.tdd.service;

import com.example.tdd.domaine.Dossier;
import com.example.tdd.domaine.DossierRepository;
import com.example.tdd.domaine.StatutDossier;

import java.time.Clock;
import java.time.Instant;
import java.util.Date;

public class DossierService {

    private final DossierRepository repository;
    private final Clock clock;

    public DossierService(DossierRepository repository, Clock clock) {
        this.repository = repository;
        this.clock = clock;
    }


    public Dossier cloturer(Long id){

        Dossier dossier = repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Dossier non trouvé")
                );

        if(dossier.getStatut()!=StatutDossier.EN_COURS)
             throw new IllegalStateException("Dossier n'est pas en cours la cloture est impossible");

        dossier.setStatut(StatutDossier.CLOTURE);
        dossier.setClotureDate(Date.from(Instant.now(clock)));

        repository.save(dossier);

        return dossier;

    }

    public Dossier renommer(Long id, String nouveauTitre) {

        validerTitre(nouveauTitre);

        Dossier dossier = repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Dossier non trouvé")
                );

        verifierDossierModifiable(dossier);

        dossier.setTitre(nouveauTitre);

         repository.save(dossier);

         return  dossier;

    }

    private void validerTitre(String titre) {
        if(titre==null || titre.isBlank())
            throw new IllegalArgumentException("Titre Invalide");

    }

    private void verifierDossierModifiable(Dossier dossier) {
        if(dossier.getStatut() == StatutDossier.CLOTURE)
            throw new IllegalStateException("Dossier cloture le renommage est refuser");
    }

}
