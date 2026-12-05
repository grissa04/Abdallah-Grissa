
package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseControllerTest {

    @Mock
    private IEntrepriseService entrepriseService;

    @InjectMocks
    private EntrepriseController controller;

    @Test
    void testAddEntreprise() {
        EntrepriseDTO dto = new EntrepriseDTO();
        dto.setNom("Esprit");
        dto.setAdresse("Tunis");

        when(entrepriseService.addEntreprise(any(Entreprise.class)))
                .thenAnswer(invocation ->invocation.getArgument(0));

        Entreprise result = controller.addEntreprise(dto);

        assertEquals("Esprit", result.getNom());
        assertEquals("Tunis", result.getAdresse());
        assertNull(result.getId());

        verify(entrepriseService).addEntreprise(any(Entreprise.class));
    }

    @Test
    void testUpdateEntreprise() {
        EntrepriseDTO dto = new EntrepriseDTO();
        dto.setId(1L);
        dto.setNom("Esprit Updated");
        dto.setAdresse("Ariana");

        Entreprise existing = new Entreprise();
        existing.setId(1L);

        when(entrepriseService.getEntrepriseById(1L))
                .thenReturn(existing);

        when(entrepriseService.updateEntreprise(existing))
                .thenReturn(existing);

        Entreprise result = controller.updateEntreprise(dto);

        assertEquals(1L, result.getId());
        assertEquals("Esprit Updated", result.getNom());
        assertEquals("Ariana", result.getAdresse());

        verify(entrepriseService).updateEntreprise(existing);
    }

    @Test
    void testUpdateEntrepriseNotFound() {
        EntrepriseDTO dto = new EntrepriseDTO();
        dto.setId(99L);

        when(entrepriseService.getEntrepriseById(99L))
                .thenReturn(null);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> controller.updateEntreprise(dto)
        );

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());

        verify(entrepriseService, never())
                .updateEntreprise(any(Entreprise.class));
    }

    @Test
    void testDeleteEntreprise() {
        controller.deleteEntreprise(1L);

        verify(entrepriseService).deleteEntreprise(1L);
    }

    @Test
    void testGetEntrepriseById() {
        Entreprise entreprise = new Entreprise();
        entreprise.setId(1L);
        entreprise.setNom("Esprit");

        when(entrepriseService.getEntrepriseById(1L))
                .thenReturn(entreprise);

        Entreprise result = controller.getEntrepriseById(1L);

        assertEquals(1L, result.getId());
        assertEquals("Esprit", result.getNom());
    }

    @Test
    void testGetAllEntreprises() {
        Entreprise entreprise = new Entreprise();

        when(entrepriseService.getAllEntreprises())
                .thenReturn(List.of(entreprise));

        List<Entreprise> result = controller.getAllEntreprises();

        assertEquals(1, result.size());

        verify(entrepriseService).getAllEntreprises();
    }
}
