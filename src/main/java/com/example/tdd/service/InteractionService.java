package com.example.tdd.service;

import com.example.tdd.domaine.Interaction;
import com.example.tdd.domaine.InteractionRepository;

import java.time.Clock;
import java.time.Instant;
import java.util.Date;

public class InteractionService {


    private final InteractionRepository interactionRepository;

    private final Clock clock;

    public InteractionService( InteractionRepository interactionRepository,  Clock clock) {
        this.interactionRepository = interactionRepository;
        this.clock = clock;
    }


    public Interaction enregistrer(Long clientId, String content){

        validerContenu(content);
        validerClientId(clientId);

        Interaction interaction = new Interaction(clientId,content, Date.from(Instant.now(clock)));

        return interactionRepository.save(interaction);

    }

    private void validerContenu( String content){
        if (content==null || content.isBlank())
            throw new IllegalArgumentException("Le contenu doit être renseigné");
    }

    private void validerClientId(Long clientId){
        if (clientId==null ||  clientId <=0)
            throw new IllegalArgumentException("Le clientId doit être renseigné");
    }
}
