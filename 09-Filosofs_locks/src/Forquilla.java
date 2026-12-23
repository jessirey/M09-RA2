
import java.util.concurrent.locks.ReentrantLock;

public class Forquilla {

    private int numeroForquilla;
    private final ReentrantLock bloqueig = new ReentrantLock(true);

    public Forquilla(int numeroForquilla) {
        this.numeroForquilla = numeroForquilla;
    }

    public int getNumeroForquilla() {
        return numeroForquilla;
    }

    public void setNumeroForquilla(int numeroForquilla) {
        this.numeroForquilla = numeroForquilla;
    }

    public void agafar() {
        bloqueig.lock();
    }

    public void deixar() {
        bloqueig.unlock();
    }
    

    
}
