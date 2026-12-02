package com.example.tdd.domaine;

import java.util.Optional;

public interface DossierRepository {

    Optional<Dossier> findById(Long id);

    Dossier save(Dossier dossier);

}
