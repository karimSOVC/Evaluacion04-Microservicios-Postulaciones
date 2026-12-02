package com.tecsup.controller;

import com.tecsup.dto.EmpresaDTO;
import com.tecsup.model.Empresa;
import com.tecsup.services.EmpresaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/empresas")
public class EmpresaController {

    @Autowired
    private EmpresaService service;

    @GetMapping
    public ResponseEntity<List<Empresa>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @PostMapping
    public ResponseEntity<?> guardar(@Valid @RequestBody EmpresaDTO dto) {

        Empresa e = new Empresa();
        e.setRuc(dto.getRuc());
        e.setRazonSocial(dto.getRazonSocial());
        e.setDireccion(dto.getDireccion());
        e.setTelefono(dto.getTelefono());
        e.setCorreo(dto.getCorreo());
        e.setEstado(dto.getEstado());

        Empresa guardado = service.guardar(e);

        return ResponseEntity.status(201).body(guardado);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtener(@PathVariable Long id) {
        Empresa e = service.obtener(id);
        return ResponseEntity.ok(e);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id,
                                        @Valid @RequestBody EmpresaDTO dto) {

        Empresa existente = service.obtener(id);

        existente.setRuc(dto.getRuc());
        existente.setRazonSocial(dto.getRazonSocial());
        existente.setDireccion(dto.getDireccion());
        existente.setTelefono(dto.getTelefono());
        existente.setCorreo(dto.getCorreo());
        existente.setEstado(dto.getEstado());

        return ResponseEntity.ok(service.guardar(existente));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.ok("Empresa eliminada correctamente");
    }
}
