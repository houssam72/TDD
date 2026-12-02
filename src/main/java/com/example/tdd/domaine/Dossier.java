package com.example.tdd.domaine;

import java.util.Date;

public class Dossier {

    private Long id;

    private String titre;

    private StatutDossier statut;

    private Date clotureDate;

    public Dossier(Long id, String titre){
        this.id=id;
        this.titre= titre;
    }

    public Dossier(Long id, String titre, StatutDossier statut) {
        this.id = id;
        this.titre = titre;
        this.statut = statut;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getTitre() {
        return titre;
    }

    public StatutDossier getStatut() {
        return statut;
    }

    public void setStatut(StatutDossier statut) {
        this.statut = statut;
    }

    public Date getClotureDate() {
        return clotureDate;
    }

    public void setClotureDate(Date clotureDate) {
        this.clotureDate = clotureDate;
    }
}
