public class Furgone extends Veicolo{
    private double maxCarico;

    public Furgone(String targa, String marca, double tariffa, double maxCarico){
        this.maxCarico = maxCarico;
        super(targa, marca, tariffa);
    }

    public double getMaxCarico() {
        return maxCarico;
    }

    public void setMaxCarico(double maxCarico) {
        this.maxCarico = maxCarico;
    }

    @Override
    public String toString() {
        return "Furgone{" +
                "maxCarico=" + maxCarico +
                '}';
    }
}
