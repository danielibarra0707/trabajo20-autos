package trabajo_CES2_Autos.Trabajo_CES2_Autos.Repositorios;

import org.springframework.stereotype.Repository;
import trabajo_CES2_Autos.Trabajo_CES2_Autos.Modelos.Categoria;
import trabajo_CES2_Autos.Trabajo_CES2_Autos.Modelos.Conductor;
import trabajo_CES2_Autos.Trabajo_CES2_Autos.Modelos.Escuderia;
import trabajo_CES2_Autos.Trabajo_CES2_Autos.Modelos.Mecanico;


import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.Stack;
import java.util.stream.Collectors;

@Repository
public class ConductorRepository {

    private final Stack<Conductor> conductoresStack = new Stack<>();
    private final Mecanico mecanico;

    public ConductorRepository() {
        Conductor c1 = new Conductor("Sebastián", Categoria.INTERMEDIO, Escuderia.FERRARI);
        Conductor c2 = new Conductor("Mateo", Categoria.NOVATO, Escuderia.MERCEDES);
        Conductor c3 = new Conductor("Valentina", Categoria.PRO, Escuderia.REDBULL);
        Conductor c4 = new Conductor("Camila", Categoria.LEGENDARIA, Escuderia.MCLAREN);
        Conductor c5 = new Conductor("Andrés", Categoria.INTERMEDIO, Escuderia.ASTON_MARTIN);

        c1.agregarVueltaRapida(90); c1.agregarVueltaRapida(88); c1.agregarVueltaRapida(91); c1.agregarVueltaRapida(87); c1.agregarVueltaRapida(89);
        c2.agregarVueltaRapida(95); c2.agregarVueltaRapida(94); c2.agregarVueltaRapida(96); c2.agregarVueltaRapida(93); c2.agregarVueltaRapida(92);
        c3.agregarVueltaRapida(85); c3.agregarVueltaRapida(84); c3.agregarVueltaRapida(86); c3.agregarVueltaRapida(83); c3.agregarVueltaRapida(82);
        c4.agregarVueltaRapida(80); c4.agregarVueltaRapida(81); c4.agregarVueltaRapida(79); c4.agregarVueltaRapida(82); c4.agregarVueltaRapida(78);
        c5.agregarVueltaRapida(89); c5.agregarVueltaRapida(90); c5.agregarVueltaRapida(88); c5.agregarVueltaRapida(91); c5.agregarVueltaRapida(92);

        conductoresStack.push(c1);
        conductoresStack.push(c2);
        conductoresStack.push(c3);
        conductoresStack.push(c4);
        conductoresStack.push(c5);

        mecanico = new Mecanico("Pedro", Categoria.PRO, Escuderia.MERCEDES, 10);
        Deque<Conductor> deque = new ArrayDeque<>(conductoresStack);
        mecanico.setConductores(deque);
    }

    public Stack<Conductor> getConductoresStack() {
        return conductoresStack;
    }

    public Mecanico getMecanico() {
        return mecanico;
    }

    public Deque<Conductor> getDequeFromStack() {
        return new ArrayDeque<>(conductoresStack);
    }

    // Método auxiliar: devuelve lista filtrada por escudería (programación funcional)
    public List<Conductor> findByEscuderia(Escuderia escuderia) {
        return getDequeFromStack()
                .stream()
                .filter(c -> c.getEscuderia() == escuderia)
                .collect(Collectors.toList());
    }
}
