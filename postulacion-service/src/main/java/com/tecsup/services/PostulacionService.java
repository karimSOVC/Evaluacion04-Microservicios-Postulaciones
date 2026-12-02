package com.tecsup.services;

import com.tecsup.client.VacanteClient;
import com.tecsup.dto.PostulacionRespuestaDTO;
import com.tecsup.exception.ResourceNotFoundException;
import com.tecsup.model.Postulacion;
import com.tecsup.repository.PostulacionRepository;
import feign.FeignException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostulacionService {

    @Autowired
    private PostulacionRepository repo;

    @Autowired
    private VacanteClient vacanteClient;

    @Autowired
    private VacanteCircuitService vacanteCircuitService;

    public List<Postulacion> listar() {
        return repo.findAll();
    }

    public Postulacion guardar(Postulacion p) {

        // antes de guardar, se verifica con OpenFeign que la vacante exista
        try {
            vacanteClient.obtenerVacante(p.getIdVacante());
        } catch (FeignException.NotFound e) {
            throw new ResourceNotFoundException(
                    "Vacante no encontrada con id: " + p.getIdVacante());
        }

        return repo.save(p);
    }

    // postulacion con los datos de su vacante (OpenFeign + Circuit Breaker)
    public PostulacionRespuestaDTO obtenerConVacante(Long id) {

        Postulacion p = obtener(id);

        PostulacionRespuestaDTO r = new PostulacionRespuestaDTO();
        r.setId(p.getId());
        r.setNombrePostulante(p.getNombrePostulante());
        r.setCorreo(p.getCorreo());
        r.setFecha(p.getFecha());
        r.setEstado(p.getEstado());
        r.setVacante(vacanteCircuitService.obtenerVacante(p.getIdVacante()));
        return r;
    }

    public Postulacion obtener(Long id) {
        return repo.findById(id).orElseThrow(
                () -> new ResourceNotFoundException(
                        "Postulación no encontrada con id: " + id
                ));
    }

    public void eliminar(Long id) {
        Postulacion postulacion =
                repo.findById(id)
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Postulación no encontrada con id: " + id)
                        );
        repo.delete(postulacion);
    }
}
