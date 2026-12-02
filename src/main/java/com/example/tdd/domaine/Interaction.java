package com.example.tdd.domaine;

import java.util.Date;

public class Interaction {

    private Long id;

    private Long clientId;

    private String clientInteraction;

    private Date creationDate;

    public Interaction(Long id, Long clientId, String clientInteraction, Date creationDate) {
        this.id = id;
        this.clientId = clientId;
        this.clientInteraction = clientInteraction;
        this.creationDate = creationDate;
    }

    public Interaction(Long id, Long clientId, String clientInteraction) {
        this.id = id;
        this.clientId = clientId;
        this.clientInteraction = clientInteraction;
    }

    public Interaction(Long clientId, String clientInteraction, Date creationDate) {
        this.clientId = clientId;
        this.clientInteraction = clientInteraction;
        this.creationDate = creationDate;
    }


    public Interaction(Long clientId, String clientInteraction) {
        this(null, clientId, clientInteraction);
    }

    public Long getId() {
        return id;
    }

    public Long getClientId() {
        return clientId;
    }

    public String getClientInteraction() {
        return clientInteraction;
    }

    public Date getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(Date creationDate) {
        this.creationDate = creationDate;
    }
}
