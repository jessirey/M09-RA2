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



    public boolean menjar() throws InterruptedException {

         while(true) {
            
            if(forquillaEsquerr.isEnUs() == false ) {
            forquillaEsquerr.setEnUs(true);

            System.out.println(getName() + " agafa la forquilla esquerra " + forquillaEsquerr.getNumero());
            if(forquillaDret.isEnUs() == false) {
                forquillaDret.setEnUs(true);
                System.out.println(getName() + " agafa la forquilla dreta " + forquillaDret.getNumero());
                System.out.println( getName() + " menja");
                Thread.sleep(rand.nextInt(1000,2000));

                forquillaEsquerr.setEnUs(false);
                forquillaDret.setEnUs(false);
                
                System.out.println( getName() + " ha acabat de menjar");
                contador = 0;
                return true;
            } else {
            forquillaEsquerr.setEnUs(false);            
            System.out.println(getName() + " deixa l'esquerra(" + forquillaEsquerr.getNumero() + ") i espera (dreta ocupada)");
          //  Thread.sleep(rand.nextInt(500,1000));
            }
        }
        contador++;
        System.out.println(getName() + " gana=" + contador);
        Thread.sleep(rand.nextInt(500,1000));        
        }
    }  

    public void pensar() throws InterruptedException { 
        
        System.out.println( getName() + " pensant");
        Thread.sleep(rand.nextInt(1000,2000));
    }


    @Override
    public void run() {

        
        try {
            while (true) {
                
                menjar();
                pensar();
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
