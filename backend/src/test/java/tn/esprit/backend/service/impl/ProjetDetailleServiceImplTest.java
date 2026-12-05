package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock
    private ProjetDetailleRepository projetDetailleRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetDetailleServiceImpl projetDetailleService;

    @Test
    void testAddProjetDetaille() {
        ProjetDetaille detail = new ProjetDetaille();

        when(projetDetailleRepository.save(detail)).thenReturn(detail);

        assertEquals(detail, projetDetailleService.addProjetDetaille(detail));
        verify(projetDetailleRepository).save(detail);
    }

    @Test
    void testUpdateProjetDetaille() {
        ProjetDetaille detail = new ProjetDetaille();

        when(projetDetailleRepository.save(detail)).thenReturn(detail);

        assertEquals(detail, projetDetailleService.updateProjetDetaille(detail));
        verify(projetDetailleRepository).save(detail);
    }

    @Test
    void testDeleteProjetDetaille() {
        projetDetailleService.deleteProjetDetaille(1L);

        verify(projetDetailleRepository).deleteById(1L);
    }

    @Test
    void testGetProjetDetailleById() {
        ProjetDetaille detail = new ProjetDetaille();

        when(projetDetailleRepository.findById(1L))
                .thenReturn(Optional.of(detail));

        assertEquals(detail, projetDetailleService.getProjetDetailleById(1L));
    }

    @Test
    void testGetProjetDetailleByIdNotFound() {
        when(projetDetailleRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertNull(projetDetailleService.getProjetDetailleById(1L));
    }

    @Test
    void testGetAllProjetsDetailles() {
        List<ProjetDetaille> details = List.of(
                new ProjetDetaille(),
                new ProjetDetaille()
        );

        when(projetDetailleRepository.findAll()).thenReturn(details);

        assertEquals(details, projetDetailleService.getAllProjetsDetailles());
    }

    @Test
    void testGetProjetDetaillesByProjet() {
        List<ProjetDetaille> details = List.of(new ProjetDetaille());

        when(projetDetailleRepository.findByProjetId(1L))
                .thenReturn(details);

        assertEquals(details, projetDetailleService.getProjetDetaillesByProjet(1L));
        verify(projetDetailleRepository).findByProjetId(1L);
    }

    @Test
    void testAssignProjetDetailleToProjet() {
        ProjetDetaille detail = new ProjetDetaille();
        Projet projet = new Projet();

        when(projetDetailleRepository.findById(1L))
                .thenReturn(Optional.of(detail));

        when(projetRepository.findById(2L))
                .thenReturn(Optional.of(projet));

        when(projetDetailleRepository.save(detail)).thenReturn(detail);

        ProjetDetaille result =
                projetDetailleService.assignProjetDetailleToProjet(1L, 2L);

        assertEquals(projet, result.getProjet());
        verify(projetDetailleRepository).save(detail);
    }
}
