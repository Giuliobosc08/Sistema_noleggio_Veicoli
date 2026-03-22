import java.time.LocalDate;

public class Noleggio {
    private Cliente cliente;
    private Veicolo veicolo;
    private LocalDate dataInizio;
    private double kmPercorsi;

    public Noleggio(Cliente cliente, Veicolo veicolo, LocalDate dataInizio, double kmPercorsi){
        this.cliente = cliente;
        this.veicolo = veicolo;
        this.dataInizio = dataInizio;
        this.kmPercorsi = kmPercorsi;
    }

    public void aggiungiKm(double km){
        kmPercorsi += km;
    }

    @Override
    public String toString() {
        return "Noleggio{" +
                "cliente=" + cliente +
                ", veicolo=" + veicolo +
                ", dataInizio=" + dataInizio +
                ", kmPercorsi=" + kmPercorsi +
                '}';
    }
}
