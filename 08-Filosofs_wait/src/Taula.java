import java.util.ArrayList;
import java.util.List;

public class Taula {

    private List<Filosof> comensals;
    private List<Forquilla> forquilles;
    private int numeroFilosofs;

    public Taula(int numeroFilosofs) {
        this.numeroFilosofs = numeroFilosofs;
        comensals = new ArrayList<>();
        forquilles = new ArrayList<>();

        for (int i = 0; i < numeroFilosofs; i++) {
            forquilles.add(new Forquilla(i));
        }

        for (int i = 0; i < numeroFilosofs; i++) {            
            Filosof filosofo = new Filosof("Comensal: fil" + i);
        }
    }


    
}
