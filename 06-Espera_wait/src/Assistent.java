import java.util.Random;

public class Assistent extends Thread {

    private Esdeveniment esdeveniment;
    private static final int PROBABILIDAD = 50;

    public Assistent(String nombre, Esdeveniment esdeveniment) {
        super(nombre);
        this.esdeveniment = esdeveniment;
    }

    @Override 
    public void run(){

        Random rand = new Random();

        try {
            while(true) {
                
                // aqui modificar la prioridad 50%
                if(rand.nextInt(100) < PROBABILIDAD) {
                    esdeveniment.ferReserva(this);
                } else {
                    esdeveniment.cancelaReserva(this);
                }
                Thread.sleep(rand.nextInt(1000));
                // poner el tiempo entre 0 y 1 segundo
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

}
