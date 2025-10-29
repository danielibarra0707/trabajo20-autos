package trabajo_CES2_Autos.Trabajo_CES2_Autos.Controladores;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import trabajo_CES2_Autos.Trabajo_CES2_Autos.Modelos.Conductor;
import trabajo_CES2_Autos.Trabajo_CES2_Autos.Modelos.Escuderia;
import trabajo_CES2_Autos.Trabajo_CES2_Autos.Modelos.Mecanico;
import trabajo_CES2_Autos.Trabajo_CES2_Autos.Repositorios.ConductorRepository;


import java.util.*;
import java.util.function.Function;

@Controller
public class  ConductorController {

    private final ConductorRepository repo;

    public ConductorController(ConductorRepository repo) {
        this.repo = repo;
    }

    @GetMapping({"/", "/vista1"})
    public String vista1(Model model) {
        Stack<Conductor> conductoresStack = repo.getConductoresStack();
        Mecanico mecanico = repo.getMecanico();
        model.addAttribute("conductoresStack", conductoresStack);
        model.addAttribute("mecanico", mecanico);
        return "vista1";
    }

    @GetMapping("/vista2")
    public String vista2(Model model) {

        Stack<Conductor> conductoresStack = repo.getConductoresStack();
        List<String> desdeStack = new ArrayList<>();

        ListIterator<Conductor> listIt = conductoresStack.listIterator();
        while (listIt.hasNext()) {
            Conductor c = listIt.next();
            desdeStack.add(c.getNombre() + " - " + c.getCategoria() + " - " + c.getEscuderia());
        }

        Deque<Conductor> deque = repo.getMecanico().getConductores();
        List<String> desdeDeque = new ArrayList<>();

        Iterator<Conductor> it = deque.iterator();
        while (it.hasNext()) {
            Conductor c = it.next();
            desdeDeque.add(c.getNombre() + " - " + c.getCategoria() + " - " + c.getEscuderia());
        }

        model.addAttribute("desdeStack", desdeStack);
        model.addAttribute("desdeDeque", desdeDeque);
        return "vista2";
    }

    @GetMapping("/vista3")
    public String vista3(Model model) {
        Stack<Conductor> conductoresStack = repo.getConductoresStack();
        Deque<Conductor> dequeConductores = new ArrayDeque<>(conductoresStack);

        List<String> conductoresFerrari = dequeConductores.stream()
                .filter(c -> c.getEscuderia() == Escuderia.FERRARI)
                .map(Conductor::getNombre)
                .toList();

        model.addAttribute("conductoresFerrari", conductoresFerrari);
        return "vista3";
    }

    @GetMapping("/vista4")
    public String vista4(Model model) {
        Function<Conductor, Integer> sumarVueltas = (Conductor c) ->
                c.getVueltasRapidas().stream().mapToInt(Integer::intValue).sum();

        Stack<Conductor> conductoresStack = repo.getConductoresStack();
        Map<String, Integer> resultados = new LinkedHashMap<>();

        for (Conductor c : conductoresStack) {
            resultados.put(c.getNombre(), sumarVueltas.apply(c));
        }

        model.addAttribute("resultados", resultados);
        return "vista4";
    }

    @GetMapping("/vista5")
    public String vista5(Model model) {
        Conductor ejemplo = repo.getConductoresStack().peek();

        Function<Conductor, Integer> funcion = (Conductor c) ->
                c.getVueltasRapidas().stream().mapToInt(Integer::intValue).sum();

        int total = ejemplo.verTotalVueltas(funcion);

        model.addAttribute("ejemploNombre", ejemplo.getNombre());
        model.addAttribute("ejemploTotal", total);

        return "vista5";
    }
}
