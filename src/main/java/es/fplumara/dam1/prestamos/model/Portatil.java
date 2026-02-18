package es.fplumara.dam1.prestamos.model;

public class Portatil extends Material{
    private int ramGB;

    public Portatil(String id, String nombre) {
        super(id, nombre);
        this.ramGB= ramGB;
    }

    public int getRamGB() {
        return ramGB;
    }

    @Override
    public String getId() {
        return "portatil";
    }


}
