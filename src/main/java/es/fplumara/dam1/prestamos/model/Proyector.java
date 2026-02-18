package es.fplumara.dam1.prestamos.model;

public class Proyector extends Material{
    int lumens;

    public Proyector(String id, String nombre, int lumens) {
        super(id, nombre);
        this.lumens = lumens;
    }

    public int getLumens() {
        return lumens;
    }

    @Override
    public String getTipo() {
        return "Proyector";
    }

}
