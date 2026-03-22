import java.time.LocalDate;

public class Main{
    public static void main(String[] args){

        Auto auto = new Auto("cfk35", "lancia", 100, 4);
        Furgone furgone = new Furgone("abc100", "mercedes", 200, 100);

        Sede sede = new Sede("bosco");
        sede.aggiungiVeicolo(auto);
        sede.aggiungiVeicolo(furgone);

        Cliente cliente = new Cliente("gb676767", "giulio", "rabbakkone");

        Noleggio noleggio = new Noleggio(cliente, auto, LocalDate.now(), 100);
        noleggio.aggiungiKm(100);

        System.out.println(sede);
        System.out.println(noleggio);

    }
        }