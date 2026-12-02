package com.tecsup.controller;

import com.tecsup.dto.VacanteDTO;
import com.tecsup.model.Vacante;
import com.tecsup.services.VacanteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vacantes")
public class VacanteController {

    @Autowired
    private VacanteService service;

    @GetMapping
    public ResponseEntity<List<Vacante>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @PostMapping
    public ResponseEntity<?> guardar(@Valid @RequestBody VacanteDTO dto) {

        Vacante v = new Vacante();
        v.setTitulo(dto.getTitulo());
        v.setDescripcion(dto.getDescripcion());
        v.setArea(dto.getArea());
        v.setFechaCierre(dto.getFechaCierre());
        v.setIdEmpresa(dto.getIdEmpresa());

        Vacante guardado = service.guardar(v);

        return ResponseEntity.status(201).body(guardado);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtener(@PathVariable Long id) {
        Vacante v = service.obtener(id);
        return ResponseEntity.ok(v);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id,
                                        @Valid @RequestBody VacanteDTO dto) {

        Vacante existente = service.obtener(id);

        existente.setTitulo(dto.getTitulo());
        existente.setDescripcion(dto.getDescripcion());
        existente.setArea(dto.getArea());
        existente.setFechaCierre(dto.getFechaCierre());
        existente.setIdEmpresa(dto.getIdEmpresa());

        return ResponseEntity.ok(service.guardar(existente));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.ok("Vacante eliminada correctamente");
    }
}
