package es.fplumara.dam1.prestamos.service;

import es.fplumara.dam1.prestamos.exception.DuplicadoException;
import es.fplumara.dam1.prestamos.exception.MaterialNoDisponible;
import es.fplumara.dam1.prestamos.exception.NoEncontradoException;
import es.fplumara.dam1.prestamos.model.EstadoMaterial;
import es.fplumara.dam1.prestamos.model.Material;
import es.fplumara.dam1.prestamos.repository.Repository;

import java.util.List;

public class MaterialService {

    private final Repository<Material> materialRepository;


    public MaterialService(Repository<Material> materialRepository) {
        this.materialRepository = materialRepository;
    }
    public Repository<Material> getMaterialRepository(){return materialRepository;}

    public void registraMaterial(Material m) {
        if (m == null || m.getId().isBlank()) {
            throw new IllegalArgumentException("El material o su id no pueden ser nulos o vacios");
        }
        if (materialRepository.findById(m.getId()).isPresent()) {
            throw new DuplicadoException("ya existe el material con id: " + m.getId());
        }
        materialRepository.save(m);

    }

    public void dardeBaja(String idMaterial) {
        Material material = materialRepository.findeById(idMaterial).orElseThrow(() -> new NoEncontradoException("Material no encontrado con id:" + idMaterial));
        if (material.getEstado() == EstadoMaterial.BAJA) {
            throw new MaterialNoDisponible("El material con id:" + idMaterial + "ya esta en baja");
        }
        material.setEstado(EstadoMaterial.BAJA);
        materialRepository.save(material);
    }

    public List<Material> listar(){ return materialRepository.listAll(); }
}




