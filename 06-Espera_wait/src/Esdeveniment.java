
import java.util.ArrayList;
import java.util.List;

public class Esdeveniment {

    private List<Assistent> assistents = new ArrayList<>();
    private int placesMax = 10;
    private int placesDisponibles;
    
    public Esdeveniment(int placesMax) {
        this.placesDisponibles = placesMax;
    }

    public synchronized void ferReserva(Assistent assistent) throws InterruptedException {

        while (placesDisponibles == 0) {
            wait();
        }
        if (!assistents.contains(assistent)) {
            assistents.add(assistent);
            placesDisponibles--;
        }
        System.out.println(assistent.getName() + " ha fet una reserva. Places disponibles: " + placesDisponibles);
    }

    public synchronized void cancelaReserva(Assistent assistent) {

        if (assistents.remove(assistent)) {

            placesDisponibles++;

            System.out.println(assistent.getName() + " ha cancel·lar una reserva. Places disponibles: " + placesDisponibles);
            notifyAll();
        } else {
            System.out.println(assistent.getName() + " no ha pogut cancel·lar una reserva inexistent. Places disponibles: " + placesDisponibles);
        }
        
        
    }

}
