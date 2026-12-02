package com.tecsup.services;

import com.tecsup.client.VacanteClient;
import com.tecsup.dto.VacanteDTO;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VacanteCircuitService {

    @Autowired
    private VacanteClient vacanteClient;

    @CircuitBreaker(
            name = "vacanteService",
            fallbackMethod = "vacanteFallback"
    )
    public VacanteDTO obtenerVacante(Long id) {

        System.out.println("Llamando a vacante-service...");

        return vacanteClient.obtenerVacante(id);
    }

    // respuesta alternativa cuando vacante-service no responde
    public VacanteDTO vacanteFallback(Long id, Exception ex) {

        System.out.println("Circuit Breaker activado: " + ex.getMessage());

        VacanteDTO dto = new VacanteDTO();
        dto.setId(id);
        dto.setTitulo("Vacante temporal no disponible");
        return dto;
    }
}
