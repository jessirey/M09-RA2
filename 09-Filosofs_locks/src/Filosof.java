import java.util.concurrent.ThreadLocalRandom;

public class Filosof extends Thread{

    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
    private long gana;
    private long iniciGana;
    private long fiGana;
    

    public Filosof(String nombre) {
        super(nombre);
        resetGana();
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

    public void menjar() throws InterruptedException {

        agafarForquilles();
        try {
            System.out.println(getName() + " menja amb gana " + calcularGana());
            esperar();
            System.out.println(getName() + " ha acabat de menjar");
            resetGana();
        } finally {
            deixarForquilles();
        }
    }

    public void agafarForquilles() {
        agafarForquillaEsquerra();
        agafarForquillaDreta();
        System.out.println(getName() + " té forquilles esq(" + forquillaEsquerra.getNumeroForquilla()
                + ") dreta(" + forquillaDreta.getNumeroForquilla() + ")");
    }

    public void agafarForquillaEsquerra() {
        forquillaEsquerra.agafar();
    }

    public void agafarForquillaDreta() {
        forquillaDreta.agafar();
    }

    public void deixarForquilles() {
        forquillaDreta.deixar();
        forquillaEsquerra.deixar();
        System.out.println(getName() + " deixa les forquilles");
    }

    public void pensar() throws InterruptedException {
        iniciGana = System.currentTimeMillis();
        System.out.println(getName() + " pensant");
        esperar();
    }

    public long calcularGana() {
        fiGana = System.currentTimeMillis();
        gana = (fiGana - iniciGana) / 1000;
        return gana;
    }

    public void resetGana() {
        iniciGana = System.currentTimeMillis();
        gana = 0;
    }

    private void esperar() throws InterruptedException {
        Thread.sleep(ThreadLocalRandom.current().nextInt(1000, 2001)); // 1s - 2s
    }

    @Override
    public void run() {
        try {
            while (!isInterrupted()) {
                menjar();
                pensar();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
