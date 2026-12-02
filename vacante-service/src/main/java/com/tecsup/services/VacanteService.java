package com.tecsup.services;

import com.tecsup.exception.ResourceNotFoundException;
import com.tecsup.model.Vacante;
import com.tecsup.repository.VacanteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VacanteService {

    @Autowired
    private VacanteRepository repo;

    public List<Vacante> listar() {
        return repo.findAll();
    }

    public Vacante guardar(Vacante v) {
        return repo.save(v);
    }

    public Vacante obtener(Long id) {
        return repo.findById(id).orElseThrow(
                () -> new ResourceNotFoundException(
                        "Vacante no encontrada con id: " + id
                ));
    }

    public void eliminar(Long id) {
        Vacante vacante =
                repo.findById(id)
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Vacante no encontrada con id: " + id)
                        );
        repo.delete(vacante);
    }
}
