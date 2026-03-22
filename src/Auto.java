public class Auto extends Veicolo{
    private int numeroPosti;

    public Auto(String targa, String marca, double tariffa, int numeroPosti){
        this.numeroPosti = numeroPosti;
        super(targa, marca, tariffa);
    }

    public int getNumeroPosti() {
        return numeroPosti;
    }

    public void setNumeroPosti(int numeroPosti) {
        this.numeroPosti = numeroPosti;
    }

    @Override
    public String toString() {
        return "Auto{" +
                "numeroPosti=" + numeroPosti +
                '}';
    }
}
