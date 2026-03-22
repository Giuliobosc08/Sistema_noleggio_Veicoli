public class Veicolo {
    private String targa;
    private String marca;
    private double tariffa;

    public Veicolo(String targa, String marca, double tariffa){
        this.targa = targa;
        this.marca = marca;
        this.tariffa = tariffa;
    }

    public String getTarga() {
        return targa;
    }

    public void setTarga(String targa) {
        this.targa = targa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public double getTariffa() {
        return tariffa;
    }

    public void setTariffa(double tariffa) {
        this.tariffa = tariffa;
    }

    @Override
    public String toString() {
        return "Veicolo{" +
                "targa='" + targa + '\'' +
                ", marca='" + marca + '\'' +
                ", tariffaGiornaliera=" + tariffa +
                '}';
    }
}
