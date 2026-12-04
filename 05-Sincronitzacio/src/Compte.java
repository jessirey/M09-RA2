public class Compte {

    private static Compte instanciaCompte;
    private float saldo;

    private Compte() {}

    public static synchronized Compte getInstanciaCompte() {

        if(instanciaCompte == null) {
            instanciaCompte = new Compte();
        }
        return instanciaCompte;
    }

    public float getSaldo(){
        return saldo;
    }

    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }
}
