public class Forquilla {

    private int numero;
    private volatile boolean enUs;
      //enum y crida de filosofo

    public Forquilla() {}

    public Forquilla(int numero, boolean enUs) {
        this.numero = numero;
        this.enUs = enUs;

    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public boolean isEnUs() {
        return enUs;
    }

    public void setEnUs(boolean enUs) {
        this.enUs = enUs;
    }
    
}
