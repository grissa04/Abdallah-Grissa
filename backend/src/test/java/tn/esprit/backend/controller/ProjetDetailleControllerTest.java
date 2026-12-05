
package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleControllerTest {

    @Mock
    private IProjetDetailleService projetDetailleService;

    @InjectMocks
    private ProjetDetailleController controller;

    @Test
    void testAddProjetDetaille() {
        ProjetDetailleDTO dto = new ProjetDetailleDTO();
        dto.setDescription("Application web");
        dto.setTechnologie("Spring Boot");
        dto.setCoutProvisoire(5000.0);
        dto.setDateDebut(LocalDate.of(2026, 12, 5));

        when(projetDetailleService.addProjetDetaille(
                any(ProjetDetaille.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ProjetDetaille result = controller.addProjetDetaille(dto);

        assertEquals("Application web", result.getDescription());
        assertEquals("Spring Boot", result.getTechnologie());
        assertEquals(5000.0, result.getCoutProvisoire());
        assertEquals(LocalDate.of(2026, 12, 5), result.getDateDebut());
        assertNull(result.getId());

        verify(projetDetailleService)
                .addProjetDetaille(any(ProjetDetaille.class));
    }

    @Test
    void testUpdateProjetDetaille() {
        ProjetDetailleDTO dto = new ProjetDetailleDTO();
        dto.setId(1L);
        dto.setDescription("Projet Updated");
        dto.setTechnologie("Angular");
        dto.setCoutProvisoire(7000.0);
        dto.setDateDebut(LocalDate.of(2026, 12, 10));

        ProjetDetaille existing = new ProjetDetaille();
        existing.setId(1L);

        when(projetDetailleService.getProjetDetailleById(1L))
                .thenReturn(existing);

        when(projetDetailleService.updateProjetDetaille(existing))
                .thenReturn(existing);

        ProjetDetaille result = controller.updateProjetDetaille(dto);

        assertEquals(1L, result.getId());
        assertEquals("Projet Updated", result.getDescription());
        assertEquals("Angular", result.getTechnologie());
        assertEquals(7000.0, result.getCoutProvisoire());
        assertEquals(LocalDate.of(2026, 12, 10), result.getDateDebut());

        verify(projetDetailleService).updateProjetDetaille(existing);
    }

    @Test
    void testUpdateProjetDetailleNotFound() {
        ProjetDetailleDTO dto = new ProjetDetailleDTO();
        dto.setId(99L);

        when(projetDetailleService.getProjetDetailleById(99L))
                .thenReturn(null);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> controller.updateProjetDetaille(dto)
        );

        assertEquals(HttpStatus.NOT_FOUND,
                exception.getStatusCode());

        verify(projetDetailleService, never())
                .updateProjetDetaille(any(ProjetDetaille.class));
    }

    @Test
    void testUpdateProjetDetailleWithoutId() {
        ProjetDetailleDTO dto = new ProjetDetailleDTO();

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> controller.updateProjetDetaille(dto)
        );

        assertEquals(HttpStatus.BAD_REQUEST,
                exception.getStatusCode());

        verifyNoInteractions(projetDetailleService);
    }

    @Test
    void testDeleteProjetDetaille() {
        controller.deleteProjetDetaille(1L);

        verify(projetDetailleService)
                .deleteProjetDetaille(1L);
    }

    @Test
    void testGetProjetDetailleById() {
        ProjetDetaille projetDetaille = new ProjetDetaille();
        projetDetaille.setId(1L);
        projetDetaille.setDescription("Application DevOps");

        when(projetDetailleService.getProjetDetailleById(1L))
                .thenReturn(projetDetaille);

        ProjetDetaille result = controller.getProjetDetailleById(1L);

        assertEquals(1L, result.getId());
        assertEquals("Application DevOps", result.getDescription());
    }

    @Test
    void testGetAllProjetsDetailles() {
        ProjetDetaille projetDetaille = new ProjetDetaille();

        when(projetDetailleService.getAllProjetsDetailles())
                .thenReturn(List.of(projetDetaille));

        List<ProjetDetaille> result =
                controller.getAllProjetsDetailles();

        assertEquals(1, result.size());

        verify(projetDetailleService).getAllProjetsDetailles();
    }

    @Test
    void testGetProjetDetaillesByProjet() {
        ProjetDetaille projetDetaille = new ProjetDetaille();

        when(projetDetailleService.getProjetDetaillesByProjet(1L))
                .thenReturn(List.of(projetDetaille));

        List<ProjetDetaille> result =
                controller.getProjetDetaillesByProjet(1L);

        assertEquals(1, result.size());

        verify(projetDetailleService)
                .getProjetDetaillesByProjet(1L);
    }

    @Test
    void testAssignProjetDetailleToProjet() {
        ProjetDetaille projetDetaille = new ProjetDetaille();

        when(projetDetailleService.assignProjetDetailleToProjet(1L, 2L))
                .thenReturn(projetDetaille);

        assertEquals(projetDetaille,
                controller.assignProjetDetailleToProjet(1L, 2L));

        verify(projetDetailleService)
                .assignProjetDetailleToProjet(1L, 2L);
    }
}
