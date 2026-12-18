public class Forquilla {

    public static final int LLIURE = -1;
    private int propietari;
    private int numeroForquilla;

    public Forquilla(int numeroForquilla) {
        this.numeroForquilla = numeroForquilla;
        this.propietari = LLIURE;
    }

    public int getPropietari() {
        return propietari;
    }

    public void setPropietari(int propietari) {
        this.propietari = propietari;
    }

    public int getNumeroForquilla() {
        return numeroForquilla;
    }

    public void setNumeroForquilla(int numeroForquilla) {
        this.numeroForquilla = numeroForquilla;
    }

    
}
