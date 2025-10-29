package trabajo_CES2_Autos.Trabajo_CES2_Autos.Modelos;

import java.util.Stack;
import java.util.function.Function;

public class Conductor {
    private String nombre;
    private Categoria categoria;
    private Escuderia escuderia;
    private Stack<Integer> vueltasRapidas;

    public Conductor() {
        this.vueltasRapidas = new Stack<>();
    }

    public Conductor(String nombre, Categoria categoria, Escuderia escuderia) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.escuderia = escuderia;
        this.vueltasRapidas = new Stack<>();
    }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }
    public void setEscuderia(Escuderia escuderia) { this.escuderia = escuderia; }

    public void agregarVueltaRapida(int tiempo) {
        this.vueltasRapidas.push(tiempo);
    }

    public String getNombre() { return nombre; }
    public Categoria getCategoria() { return categoria; }
    public Escuderia getEscuderia() { return escuderia; }
    public Stack<Integer> getVueltasRapidas() { return vueltasRapidas; }

    public int verTotalVueltas(Function<Conductor, Integer> funcion) {
        Integer total = funcion.apply(this);
        System.out.println("Total de vueltas rápidas de " + nombre + " = " + total);
        return total != null ? total : 0;
    }
}
