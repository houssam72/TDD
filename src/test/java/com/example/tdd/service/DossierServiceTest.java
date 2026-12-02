package com.example.tdd.service;

import com.example.tdd.domaine.Dossier;
import com.example.tdd.domaine.DossierRepository;
import com.example.tdd.domaine.StatutDossier;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.Date;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DossierServiceTest {

    @Mock
    DossierRepository repository;

    DossierService service;

    @BeforeEach
    void setUp() {
        Clock clock = Clock.fixed(
                Instant.parse("2026-12-01T16:45:00Z"),
                ZoneOffset.UTC
        );

        service = new DossierService(repository, clock);
    }


    @Test
    void devraitRenommerUnDossierExistant() {


        Dossier dossier = new Dossier(1L, "Credit immobilier");


        when(repository.findById(1L)).thenReturn(Optional.of(dossier));


        Dossier result =service.renommer(1L, "Credit habitation");


        assertEquals(1L,result.getId());
        assertEquals("Credit habitation",result.getTitre());


        ArgumentCaptor<Dossier> captor =
                ArgumentCaptor.forClass(Dossier.class);

        verify(repository).findById(1L);
        verify(repository).save(captor.capture());

        assertEquals(1L, captor.getValue().getId());
        assertEquals("Credit habitation", captor.getValue().getTitre());


    }


    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void devraitRefuserUnTitreInvalide(String titre) {

        IllegalArgumentException error = assertThrows(
                IllegalArgumentException.class,
                ()->service.renommer(1L, titre)
        );

        assertEquals("Titre Invalide", error.getMessage());

        verifyNoInteractions(repository);


    }

    @Test
    void devraitRefuserRenommageDossierCloture() {

        // Arrange
        Dossier dossier = new Dossier(1L, "Credit immobilier", StatutDossier.CLOTURE);

        when(repository.findById(1L)).thenReturn(Optional.of(dossier));


        // Act + Assert
        IllegalStateException error = assertThrows(
                IllegalStateException.class,
                ()-> service.renommer(1L,"Credit automobile") );

        assertEquals("Dossier cloture le renommage est refuser",error.getMessage());

        verify(repository,never()).save(any(Dossier.class));

        assertEquals("Credit immobilier",dossier.getTitre());
    }

    @Test
    void devraitRefuserRenommageDossierInexistant() {

        // Arrange
        when(repository.findById(1L)).thenReturn(Optional.empty());


        // Act + Assert
        IllegalArgumentException error = assertThrows(
                IllegalArgumentException.class,
                ()->service.renommer(1L, "titre")
        );

        assertEquals("Dossier non trouvé", error.getMessage());
        verify(repository,never()).save(any(Dossier.class));
    }

    @Test
    void devraitCloturerUnDossierEnCours(){

        Dossier dossier = new Dossier(1L, "Credit immobilier",StatutDossier.EN_COURS);

        when(repository.findById(1L)).thenReturn(Optional.of(dossier));

        Dossier dossierSaved= service.cloturer(1L);

        assertEquals(StatutDossier.CLOTURE, dossierSaved.getStatut());
        assertEquals("Credit immobilier", dossierSaved.getTitre());
        assertEquals(1L, dossierSaved.getId());
        Date dateAttendue = Date.from(
                Instant.parse("2026-12-01T16:45:00Z")
        );

        assertEquals(dateAttendue, dossierSaved.getClotureDate());
        assertSame(dossier,dossierSaved);

        verify(repository).save(same(dossier));

    }

    @Test
    void devraitRefuserClotureDossierDejaCloture() {

        Dossier dossier = new Dossier(1L, "Credit immobilier",StatutDossier.CLOTURE);

        when(repository.findById(1L)).thenReturn(Optional.of(dossier));

        IllegalStateException error =  assertThrows(IllegalStateException.class,()->service.cloturer(1L));

        assertEquals("Dossier n'est pas en cours la cloture est impossible", error.getMessage());

        assertEquals(StatutDossier.CLOTURE, dossier.getStatut());
        verify(repository,never()).save(any(Dossier.class));
    }

}
