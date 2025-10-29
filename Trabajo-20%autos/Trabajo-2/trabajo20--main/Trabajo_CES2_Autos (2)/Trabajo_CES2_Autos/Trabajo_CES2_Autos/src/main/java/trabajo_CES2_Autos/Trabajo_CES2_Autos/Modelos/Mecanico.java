package trabajo_CES2_Autos.Trabajo_CES2_Autos.Modelos;

import java.util.ArrayDeque;
import java.util.Deque;

public class Mecanico {
    private String nombre;
    private Categoria categoria;
    private Escuderia escuderia;
    private Deque<Conductor> conductores;
    private int carrerasGanadas;

    public Mecanico() {
        this.conductores = new ArrayDeque<>();
    }

    public Mecanico(String nombre, Categoria categoria, Escuderia escuderia, int carrerasGanadas) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.escuderia = escuderia;
        this.carrerasGanadas = carrerasGanadas;
        this.conductores = new ArrayDeque<>();
    }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }
    public void setEscuderia(Escuderia escuderia) { this.escuderia = escuderia; }
    public void setCarrerasGanadas(int carrerasGanadas) { this.carrerasGanadas = carrerasGanadas; }
    public void setConductores(Deque<Conductor> conductores) { this.conductores = conductores; }

    public void agregarConductor(Conductor conductor) {
        this.conductores.add(conductor);
    }

    public String getNombre() { return nombre; }
    public Categoria getCategoria() { return categoria; }
    public Escuderia getEscuderia() { return escuderia; }
    public int getCarrerasGanadas() { return carrerasGanadas; }
    public Deque<Conductor> getConductores() { return conductores; }
}

