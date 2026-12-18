import java.util.Random;

public class Filosof extends Thread{

    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
    private int contador;
    private int numeroComensal;
    private Random rand = new Random();
    

    public Filosof(String nombre, int numeroComensal) {
        super(nombre);
        this.numeroComensal =  numeroComensal;
    }

    public Forquilla getForquillaDreta() {
        return forquillaDreta;
    }

    public void setForquillaDreta(Forquilla forquillaDreta) {
        this.forquillaDreta = forquillaDreta;
    }

    public Forquilla getForquillaEsquerra() {
        return forquillaEsquerra;
    }

    public void setForquillaEsquerra(Forquilla forquillaEsquerra) {
        this.forquillaEsquerra = forquillaEsquerra;
    }

    public int getNumeroComensal() {
        return numeroComensal;
    }

    public void setNumeroComensal(int numeroComensal) {
        this.numeroComensal = numeroComensal;
    }

    public synchronized  void menjar() throws InterruptedException {

        System.out.println(getName() + " menja");
        wait(rand.nextInt(1000, 2000));

        System.out.println(getName() + " ha acabat de menjar");
    }

    public void agafarForquilles(Filosof filosofo) throws InterruptedException {

        synchronized(Filosof.class) {
        
        System.out.println(filosofo.getName() + " intenta agafar forquilla esquerra");

            while (true) {
                if (agafarForquillaEsquerra(filosofo)) {
                    if (agafarForquillaDreta(filosofo)) {
                        System.out.println(filosofo.getName() + " té forquilles esq("
                                + filosofo.forquillaEsquerra.getNumeroForquilla() + ") dreta("
                                + filosofo.forquillaDreta.getNumeroForquilla() + ") i gana:" + filosofo.contador);
                        return;
                    }
                    filosofo.forquillaEsquerra.setPropietari(Forquilla.LLIURE);
                    System.out.println(filosofo.getName() + " espera forquilla dreta en mans de:" + filosofo.forquillaDreta.getPropietari());
                } else {
                    System.out.println(filosofo.getName() + " espera forquilla esq en mans de:" + filosofo.forquillaEsquerra.getPropietari());
                }    

                Filosof.class.wait(rand.nextInt(500, 1000));
            }
        }
    }


    public static boolean agafarForquillaEsquerra(Filosof filosofo) {

        if(filosofo.forquillaEsquerra.getPropietari() == Forquilla.LLIURE) {
            filosofo.forquillaEsquerra.setPropietari(filosofo.numeroComensal);
            return true;
        }
        return false;
    }

    
    public static boolean agafarForquillaDreta(Filosof filosofo) {

        if(filosofo.forquillaDreta.getPropietari() == Forquilla.LLIURE) {
            filosofo.forquillaDreta.setPropietari(filosofo.numeroComensal);
            return true;
        }
        return false;
    }

    public static void dixarForquilles(Filosof filosofo) {

        synchronized (Filosof.class) {
            
            if(filosofo.forquillaEsquerra.getPropietari() == filosofo.numeroComensal) {
                filosofo.forquillaEsquerra.setPropietari(Forquilla.LLIURE);
            }

            if(filosofo.forquillaDreta.getPropietari() == filosofo.numeroComensal) {
                filosofo.forquillaDreta.setPropietari(Forquilla.LLIURE);
            }    

            Filosof.class.notifyAll();
        }
    }

    public synchronized void pensar() throws InterruptedException {

        System.out.println(getName() + " pensant");
        wait(rand.nextInt(1000, 2000));
    }

    @Override
    public void run() {

        try {
            while (true) {
                
                agafarForquilles(this);            
                menjar();
                dixarForquilles(this);
                pensar();
                contador = 0; 
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
