package com.example.tdd.service;

import com.example.tdd.domaine.Interaction;
import com.example.tdd.domaine.InteractionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class InteractionServiceTest {

    @Mock
    InteractionRepository interactionRepos;

    InteractionService service;

    @BeforeEach
    void setUp() {
        Clock clock = Clock.fixed(
                Instant.parse("2026-12-01T16:45:00Z"),
                ZoneOffset.UTC
        );

        service = new InteractionService(interactionRepos,clock);
    }


    @Test
    void devraitEnregistrerUneInteractionClient() {

        // Arrange
        Interaction interaction = new Interaction(10L,1L,"Retour de commande");

        when(interactionRepos.save(any(Interaction.class))).thenReturn(interaction);

        // Act

        Interaction interactionSaved= service.enregistrer(1L,"Retour de commande");

        // Assert

        ArgumentCaptor<Interaction> captor =
                ArgumentCaptor.forClass(Interaction.class);

        verify(interactionRepos).save(captor.capture());

        assertNull(captor.getValue().getId());
        assertEquals(1L, captor.getValue().getClientId());
        assertEquals("Retour de commande", captor.getValue().getClientInteraction());

        assertEquals(10L, interactionSaved.getId());
        assertEquals(1L, interactionSaved.getClientId());
        assertEquals("Retour de commande", interactionSaved.getClientInteraction());

        assertSame(interaction,interactionSaved);

    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void devraitRefuserUneInteractionAvecContenuInvalide(String contenu) {

        IllegalArgumentException error= assertThrows(IllegalArgumentException.class,()->service.enregistrer(1L,contenu));


        assertEquals("Le contenu doit être renseigné",error.getMessage());
        verifyNoInteractions(interactionRepos);
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(longs = {0L, -1L})
    void devraitRefuserUneInteractionAvecClientIdInvalide(Long ClientId) {

        IllegalArgumentException error= assertThrows(IllegalArgumentException.class,()->service.enregistrer(ClientId,"contenu"));


        assertEquals("Le clientId doit être renseigné",error.getMessage());
        verifyNoInteractions(interactionRepos);
    }



    @Test
    void devraitEnregistrerLaDateDeCreationInteraction() {

        // Arrange
        Date dateAttendue = Date.from(
                Instant.parse("2026-12-01T16:45:00Z")
        );
        Interaction interaction = new Interaction(10L,1L,"Retour de commande", dateAttendue);

        when(interactionRepos.save(any(Interaction.class))).thenReturn(interaction);

        // Act

        Interaction interactionSaved= service.enregistrer(1L,"Retour de commande");

        // Assert

        ArgumentCaptor<Interaction> captor =
                ArgumentCaptor.forClass(Interaction.class);

        verify(interactionRepos).save(captor.capture());

        assertNull(captor.getValue().getId());
        assertEquals(1L, captor.getValue().getClientId());
        assertEquals("Retour de commande", captor.getValue().getClientInteraction());
        assertEquals(dateAttendue,captor.getValue().getCreationDate());


        assertEquals(10L, interactionSaved.getId());
        assertEquals(1L, interactionSaved.getClientId());
        assertEquals("Retour de commande", interactionSaved.getClientInteraction());
        assertEquals(dateAttendue, interactionSaved.getCreationDate());

        assertSame(interaction,interactionSaved);

    }


}
