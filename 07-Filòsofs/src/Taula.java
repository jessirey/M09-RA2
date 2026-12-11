import java.util.List;

public class Taula extends Thread {

    private static Forquilla forquilles = new Forquilla();

    private static Filosof comensals = new Filosof(forquilles);
    // cada filosofo y con sus tenedores

    private int numeroFilosofs;
    private int numeroForquilles;
    

    public static Forquilla getForquilles() {
        return forquilles;
    }
    public static void setForquilles(Forquilla forquilles) {
        Taula.forquilles = forquilles;
    }
    public static Filosof getComensals() {
        return comensals;
    }
    public static void setComensals(Filosof comensals) {
        Taula.comensals = comensals;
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

    public Taula() {
        this.numeroFilosofs =4;
        this.numeroForquilles = 4;
        // asignacion de las forquilles

    }
    public void showTaula(List<Forquilla> forquillas, List<Filosof> comensals) {

        for (int j = 0; j < forquillas.size(); j++) {
        
            System.printf("%s:fil$d esq:%d dret:%d", comensals.getName(), i, forquillas.getNumero(), forquillas.getNumero());
        }
    }

    public void cridarATaula() {
        ((Thread) comensals).start();
    }

    @Override
    public void run() {


        Taula mesa = new Taula();
        showTaula(comensals());
        cridarATaula();
       
        
        
    }
    



}
