
package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeControllerTest {

    @Mock
    private IEquipeService equipeService;

    @InjectMocks
    private EquipeController controller;

    @Test
    void testAddEquipe() {
        EquipeDTO dto = new EquipeDTO();
        dto.setNom("Equipe Java");
        dto.setSpecialite("Developpement");

        when(equipeService.addEquipe(any(Equipe.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Equipe result = controller.addEquipe(dto);

        assertEquals("Equipe Java", result.getNom());
        assertEquals("Developpement", result.getSpecialite());
        assertNull(result.getId());

        verify(equipeService).addEquipe(any(Equipe.class));
    }

    @Test
    void testUpdateEquipe() {
        EquipeDTO dto = new EquipeDTO();
        dto.setId(1L);
        dto.setNom("Equipe Updated");
        dto.setSpecialite("DevOps");

        Equipe existing = new Equipe();
        existing.setId(1L);

        when(equipeService.getEquipeById(1L))
                .thenReturn(existing);

        when(equipeService.updateEquipe(existing))
                .thenReturn(existing);

        Equipe result = controller.updateEquipe(dto);

        assertEquals(1L, result.getId());
        assertEquals("Equipe Updated", result.getNom());
        assertEquals("DevOps", result.getSpecialite());

        verify(equipeService).updateEquipe(existing);
    }

    @Test
    void testUpdateEquipeNotFound() {
        EquipeDTO dto = new EquipeDTO();
        dto.setId(99L);

        when(equipeService.getEquipeById(99L))
                .thenReturn(null);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> controller.updateEquipe(dto)
        );

        assertEquals(HttpStatus.NOT_FOUND,
                exception.getStatusCode());

        verify(equipeService, never())
                .updateEquipe(any(Equipe.class));
    }

    @Test
    void testDeleteEquipe() {
        controller.deleteEquipe(1L);

        verify(equipeService).deleteEquipe(1L);
    }

    @Test
    void testGetEquipeById() {
        Equipe equipe = new Equipe();
        equipe.setId(1L);

        when(equipeService.getEquipeById(1L))
                .thenReturn(equipe);

        assertEquals(equipe, controller.getEquipeById(1L));
    }

    @Test
    void testGetAllEquipes() {
        Equipe equipe = new Equipe();

        when(equipeService.getAllEquipes())
                .thenReturn(List.of(equipe));

        assertEquals(1, controller.getAllEquipes().size());

        verify(equipeService).getAllEquipes();
    }

    @Test
    void testGetEquipesByEntreprise() {
        Equipe equipe = new Equipe();

        when(equipeService.getEquipesByEntreprise(1L))
                .thenReturn(List.of(equipe));

        List<Equipe> result =
                controller.getEquipesByEntreprise(1L);

        assertEquals(1, result.size());

        verify(equipeService).getEquipesByEntreprise(1L);
    }

    @Test
    void testAssignEquipeToEntreprise() {
        Equipe equipe = new Equipe();

        when(equipeService.assignEquipeToEntreprise(1L, 2L))
                .thenReturn(equipe);

        assertEquals(equipe,
                controller.assignEquipeToEntreprise(1L, 2L));

        verify(equipeService)
                .assignEquipeToEntreprise(1L, 2L);
    }

    @Test
    void testAssignEquipeToProjet() {
        Equipe equipe = new Equipe();

        when(equipeService.assignEquipeToProjet(1L, 2L))
                .thenReturn(equipe);

        assertEquals(equipe,
                controller.assignEquipeToProjet(1L, 2L));

        verify(equipeService)
                .assignEquipeToProjet(1L, 2L);
    }
}
