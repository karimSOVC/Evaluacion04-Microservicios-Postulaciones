package com.tecsup.controller;

import com.tecsup.dto.PostulacionDTO;
import com.tecsup.model.Postulacion;
import com.tecsup.services.PostulacionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/postulaciones")
public class PostulacionController {

    @Autowired
    private PostulacionService service;

    @GetMapping
    public ResponseEntity<List<Postulacion>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @PostMapping
    public ResponseEntity<?> guardar(@Valid @RequestBody PostulacionDTO dto) {

        Postulacion p = new Postulacion();
        p.setIdVacante(dto.getIdVacante());
        p.setNombrePostulante(dto.getNombrePostulante());
        p.setCorreo(dto.getCorreo());
        p.setFecha(dto.getFecha());
        p.setEstado(dto.getEstado());

        Postulacion guardado = service.guardar(p);

        return ResponseEntity.status(201).body(guardado);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtener(@PathVariable Long id) {
        // devuelve la postulacion con los datos de la vacante
        return ResponseEntity.ok(service.obtenerConVacante(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id,
                                        @Valid @RequestBody PostulacionDTO dto) {

        Postulacion existente = service.obtener(id);

        existente.setIdVacante(dto.getIdVacante());
        existente.setNombrePostulante(dto.getNombrePostulante());
        existente.setCorreo(dto.getCorreo());
        existente.setFecha(dto.getFecha());
        existente.setEstado(dto.getEstado());

        return ResponseEntity.ok(service.guardar(existente));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.ok("Postulación eliminada correctamente");
    }
}
