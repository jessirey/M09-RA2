public class Filosof extends Thread{

    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
    private int contador;
    private int numeroComensal;

    public Filosof(String nombre) {
        super(nombre);
        this.numeroComensal =  ((Forquilla) forquillaDreta).getPropietari(); 
        this.numeroComensal = forquillaEsquerra.getPropietari();
    }

    public void menjar() {}
    public void agafarForquilles() {}
    public void agafarForquillaEsquerra() {}
    public void agafarForquillaDreta() {}
    public void dixarForquilles() {}

    public void pensar() {}

    @Override
    public void run() {}
}
