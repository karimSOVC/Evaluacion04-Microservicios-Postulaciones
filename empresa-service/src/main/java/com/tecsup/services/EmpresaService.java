package com.tecsup.services;

import com.tecsup.exception.ResourceNotFoundException;
import com.tecsup.model.Empresa;
import com.tecsup.repository.EmpresaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpresaService {

    @Autowired
    private EmpresaRepository repo;

    public List<Empresa> listar() {
        return repo.findAll();
    }

    public Empresa guardar(Empresa e) {
        return repo.save(e);
    }

    public Empresa obtener(Long id) {
        return repo.findById(id).orElseThrow(
                () -> new ResourceNotFoundException(
                        "Empresa no encontrada con id: " + id
                ));
    }

    public void eliminar(Long id) {
        Empresa empresa =
                repo.findById(id)
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Empresa no encontrada con id: " + id)
                        );
        repo.delete(empresa);
    }
}
