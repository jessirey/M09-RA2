import java.util.Random;

public class Filosof extends Thread{

    private Forquilla forquilla;
    private String nombre;
    private boolean forquillaDret;
    private boolean forquillaEsquerr;
    private int contador;
    private Random rand = new Random();

    public Filosof(Forquilla forquilles) {
        this.forquilla = forquilles;
    }

    public Filosof(String nombre, Forquilla forquilla) {
        super(nombre);
        this.forquilla = new Forquilla();
    }  

    
    public boolean menjarr(boolean forquillaEsquerra, boolean forquillaDreta) { 

        if(forquillaEsquerra == true) {
            if(forquillaDreta == true) {
               rand.nextInt(2000);
                return true;
            } else {
                rand.nextInt(1000);
                contador++;
                return false; // no esta comiendo
            }
        }else{
            rand.nextInt(1000);
            contador++;
        }
        return false;
        
    }  

    public boolean pensar() { 
      
            rand.nextInt(2000);
    }


    public static void main(String[] args) {
        
    }

}
