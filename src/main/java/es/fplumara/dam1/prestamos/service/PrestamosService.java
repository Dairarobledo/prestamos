package es.fplumara.dam1.prestamos.service;

import es.fplumara.dam1.prestamos.exception.MaterialNoDisponible;
import es.fplumara.dam1.prestamos.model.EstadoMaterial;
import es.fplumara.dam1.prestamos.model.Material;
import es.fplumara.dam1.prestamos.model.Prestamo;
import es.fplumara.dam1.prestamos.repository.Repository;

import java.time.LocalDate;
import java.util.UUID;

public class PrestamosService {
    private final Repository<Material> materialRepository;
    private final Repository<Prestamo> prestamoRepository;

    public PrestamosService(Repository<Material> materialRepository, Repository<Prestamo> prestamoRepository) {
        this.materialRepository = materialRepository;
        this.prestamoRepository = prestamoRepository;
    }

    public Prestamo crearPrestamo(String idMaterial, String profesor, LocalDate fecha) {
        if (idMaterial == null || idMaterial.isBlank() || profesor == null || profesor.isBlank() || fecha == null) {
            throw new IllegalArgumentException("Los parametros reguistrados no pueden ser nulos o vacios");
        }

        Material material = materialRepository.findById(idMaterial)
                .orElseThrow(() -> new MaterialNoDisponible("no hay"));

        if (material.getEstado() != EstadoMaterial.DISPONIBLE) {
            throw new MaterialNoDisponible("Material :" + idMaterial + "no esta disponible (estado: " + material.getEstado() + ")");
        }
        material.setEstado(EstadoMaterial.PRESTADO);
        materialRepository.save(material);

        String idPrestamo = UUID.randomUUID().toString();
        Prestamo prestamo = new Prestamo(idPrestamo, idMaterial, profesor, fecha);
        prestamoRepository.save(prestamo);


        return prestamo;

    }
}

