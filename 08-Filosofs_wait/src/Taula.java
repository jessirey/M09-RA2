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
            Filosof filosofo = new Filosof("Fil" + i , i);
            filosofo.setForquillaEsquerra(forquilles.get(i));
            filosofo.setForquillaDreta(forquilles.get((i+1) % numeroFilosofs));

            comensals.add(filosofo);
        }
    }

    public List<Forquilla> getForquilles() {
        return forquilles;
    }


    public void setForquilles(List<Forquilla> forquilles) {
        this.forquilles = forquilles;
    }


    public List<Filosof> getComensals() {
        return comensals;
    }


    public void setComensals(List<Filosof> comensals) {
        this.comensals = comensals;
    }


    public int getNumeroFilosofs() {
        return numeroFilosofs;
    }
    public void setNumeroFilosofs(int numeroFilosofs) {
        this.numeroFilosofs = numeroFilosofs;
    }
    
        
    public void showTaula() {

        for (Filosof filosofo : comensals) {
        
            System.out.printf("Comensal:%s esq:%d dret:%d\n", filosofo.getName(), filosofo.getForquillaEsquerra().getNumeroForquilla(), filosofo.getForquillaDreta().getNumeroForquilla());
        }
        System.out.println("-----------------------------");
    }

    public void cridarATaula() {

        for (Filosof filosofo : comensals) {
            filosofo.start(); 
        }
    }

    
    public static void main(String[] args) {
        
        Taula taula = new Taula(4);
        taula.showTaula();
        taula.cridarATaula();
    }

    
}
