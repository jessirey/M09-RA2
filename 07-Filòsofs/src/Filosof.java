import java.util.Random;

public class Filosof extends Thread{

    private Forquilla forquillaDret;
    private Forquilla forquillaEsquerr;
    private int contador;
    private Random rand = new Random();

    public Filosof(String nombre) {
        super(nombre);
    }

        
    public Forquilla getForquillaDret() {
        return forquillaDret;
    }


    public void setForquillaDret(Forquilla forquillaDret) {
        this.forquillaDret = forquillaDret;
    }


    public Forquilla getForquillaEsquerr() {
        return forquillaEsquerr;
    }

    public void setForquillaEsquerr(Forquilla forquillaEsquerr) {
        this.forquillaEsquerr = forquillaEsquerr;
    }

    public int getContador() {
        return contador;
    }

    public void setContador(int contador) {
        this.contador = contador;
    }



    public boolean menjar() {

        
        return false;
    }  

    public void pensar() { 
      
            rand.nextInt(2000);
    }


    @Override
    public void run() {

    }

}
