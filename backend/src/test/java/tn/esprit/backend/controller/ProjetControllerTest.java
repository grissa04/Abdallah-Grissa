
package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetControllerTest {

    @Mock
    private IProjetService projetService;

    @InjectMocks
    private ProjetController controller;

    @Test
    void testAddProjet() {
        ProjetDTO dto = new ProjetDTO();
        dto.setSujet("Application DevOps");

        when(projetService.addProjet(any(Projet.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Projet result = controller.addProjet(dto);

        assertEquals("Application DevOps", result.getSujet());
        assertNull(result.getId());

        verify(projetService).addProjet(any(Projet.class));
    }

    @Test
    void testUpdateProjet() {
        ProjetDTO dto = new ProjetDTO();
        dto.setId(1L);
        dto.setSujet("Projet Updated");

        Projet existing = new Projet();
        existing.setId(1L);

        when(projetService.getProjetById(1L))
                .thenReturn(existing);

        when(projetService.updateProjet(existing))
                .thenReturn(existing);

        Projet result = controller.updateProjet(dto);

        assertEquals(1L, result.getId());
        assertEquals("Projet Updated", result.getSujet());

        verify(projetService).updateProjet(existing);
    }

    @Test
    void testUpdateProjetNotFound() {
        ProjetDTO dto = new ProjetDTO();
        dto.setId(99L);

        when(projetService.getProjetById(99L))
                .thenReturn(null);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> controller.updateProjet(dto)
        );

        assertEquals(HttpStatus.NOT_FOUND,
                exception.getStatusCode());

        verify(projetService, never())
                .updateProjet(any(Projet.class));
    }

    @Test
    void testUpdateProjetWithoutId() {
        ProjetDTO dto = new ProjetDTO();
        dto.setSujet("Projet sans ID");

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> controller.updateProjet(dto)
        );

        assertEquals(HttpStatus.BAD_REQUEST,
                exception.getStatusCode());

        verifyNoInteractions(projetService);
    }

    @Test
    void testDeleteProjet() {
        controller.deleteProjet(1L);

        verify(projetService).deleteProjet(1L);
    }

    @Test
    void testGetProjetById() {
        Projet projet = new Projet();
        projet.setId(1L);
        projet.setSujet("DevOps");

        when(projetService.getProjetById(1L))
                .thenReturn(projet);

        Projet result = controller.getProjetById(1L);

        assertEquals(1L, result.getId());
        assertEquals("DevOps", result.getSujet());
    }

    @Test
    void testGetAllProjets() {
        Projet projet = new Projet();

        when(projetService.getAllProjets())
                .thenReturn(List.of(projet));

        List<Projet> result = controller.getAllProjets();

        assertEquals(1, result.size());

        verify(projetService).getAllProjets();
    }
}
