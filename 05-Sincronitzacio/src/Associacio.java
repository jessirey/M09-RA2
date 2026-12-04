import java.util.Locale;

public class Associacio {
    private int numSocis = 1000;
    private Soci[] socis;

    public Associacio() {
        socis = new Soci[numSocis];
    }

    
    public void iniciaCompteTempsSocis() {

        Compte compte = Compte.getInstanciaCompte();

        for (int i = 0; i < numSocis; i++) {
            socis[i] = new Soci(compte);
            socis[i].start();
        }
    }

    public void esperaPeriodeSocis() {

        for (int i = 0; i < numSocis; i++) {

            try {
                socis[i].join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public void mostraBalancComptes() {

        float saldo = Compte.getInstanciaCompte().getSaldo();
        System.out.println(String.format(Locale.forLanguageTag("ca-ES"), "Saldo: %.2f", saldo));
    }

    public static void main(String[] args) {

        Associacio associacio = new Associacio();
        
        associacio.iniciaCompteTempsSocis();
        associacio.esperaPeriodeSocis();
        associacio.mostraBalancComptes();
    }

}
