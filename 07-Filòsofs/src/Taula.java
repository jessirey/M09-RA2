import java.util.ArrayList;
import java.util.List;

public class Taula{

    private List<Forquilla> forquilles;

    private List<Filosof> comensals;
    // cada filosofo y con sus tenedores

    private int numeroFilosofs;
    private int numeroForquilles;
    
    public Taula(int numeroFilosofs) {

        this.numeroFilosofs = numeroFilosofs;
        this.numeroForquilles = numeroFilosofs;
        comensals = new ArrayList<>();
        forquilles = new ArrayList<>();


        for (int i = 0; i < numeroFilosofs; i++) {
            forquilles.add(new Forquilla(i, false));
        }

        for (int i = 0; i < numeroFilosofs; i++) {
            Filosof filosofo = new Filosof("Comensal: fil" + i);
            filosofo.setForquillaEsquerr(forquilles.get(i));
            filosofo.setForquillaDret(forquilles.get((i+1) % numeroFilosofs));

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
    public int getNumeroForquilles() {
        return numeroForquilles;
    }
    public void setNumeroForquilles(int numeroForquilles) {
        this.numeroForquilles = numeroForquilles;
    }

    
    public void showTaula() {

        for (Filosof filosofo : comensals) {
        
            System.out.printf("%s esq:%d dret:%d\n", filosofo.getName(), filosofo.getForquillaEsquerr().getNumero(), filosofo.getForquillaDret().getNumero());
        }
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
