import java.util.ArrayList;
import java.util.List;

public class Organitzador {

    public static void main(String[] args) {
        
    
        Esdeveniment esdeveniment = new Esdeveniment(5);

        List<Assistent> assistents = new ArrayList<>(10);
        
        for (int i = 0; i < 10; i++) {
            assistents.add(new Assistent("Assistent-" + i, esdeveniment));
        }
        
        for(Assistent assistent : assistents) {
            assistent.start();
            
        }
    }    
}
