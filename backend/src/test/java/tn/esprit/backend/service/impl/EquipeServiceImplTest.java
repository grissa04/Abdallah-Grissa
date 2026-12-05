
package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    private EquipeRepository equipeRepository;

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private EquipeServiceImpl equipeService;

    @Test
    void testAddEquipe() {
        Equipe equipe = new Equipe();

        when(equipeRepository.save(equipe)).thenReturn(equipe);

        assertEquals(equipe, equipeService.addEquipe(equipe));
        verify(equipeRepository).save(equipe);
    }

    @Test
    void testUpdateEquipe() {
        Equipe equipe = new Equipe();

        when(equipeRepository.save(equipe)).thenReturn(equipe);

        assertEquals(equipe, equipeService.updateEquipe(equipe));
        verify(equipeRepository).save(equipe);
    }

    @Test
    void testDeleteEquipe() {
        equipeService.deleteEquipe(1L);

        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void testGetEquipeById() {
        Equipe equipe = new Equipe();

        when(equipeRepository.findById(1L))
                .thenReturn(Optional.of(equipe));

        assertEquals(equipe, equipeService.getEquipeById(1L));
    }

    @Test
    void testGetEquipeByIdNotFound() {
        when(equipeRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertNull(equipeService.getEquipeById(1L));
    }

    @Test
    void testGetAllEquipes() {
        List<Equipe> equipes = List.of(new Equipe(), new Equipe());

        when(equipeRepository.findAll()).thenReturn(equipes);

        assertEquals(equipes, equipeService.getAllEquipes());
    }

    @Test
    void testGetEquipesByEntreprise() {
        List<Equipe> equipes = List.of(new Equipe());

        when(equipeRepository.findByEntrepriseId(1L))
                .thenReturn(equipes);

        assertEquals(equipes, equipeService.getEquipesByEntreprise(1L));
        verify(equipeRepository).findByEntrepriseId(1L);
    }

    @Test
    void testAssignEquipeToEntreprise() {
        Equipe equipe = new Equipe();
        Entreprise entreprise = new Entreprise();

        when(equipeRepository.findById(1L))
                .thenReturn(Optional.of(equipe));

        when(entrepriseRepository.findById(2L))
                .thenReturn(Optional.of(entreprise));

        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe result = equipeService.assignEquipeToEntreprise(1L, 2L);

        assertEquals(entreprise, result.getEntreprise());
        verify(equipeRepository).save(equipe);
    }

    @Test
    void testAssignEquipeToProjet() {
        Equipe equipe = mock(Equipe.class, RETURNS_DEEP_STUBS);
        Projet projet = new Projet();

        when(equipeRepository.findById(1L))
                .thenReturn(Optional.of(equipe));

        when(projetRepository.findById(2L))
                .thenReturn(Optional.of(projet));

        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe result = equipeService.assignEquipeToProjet(1L, 2L);

        assertSame(equipe, result);
        verify(equipe.getProjets()).add(projet);
        verify(equipeRepository).save(equipe);
    }
}
