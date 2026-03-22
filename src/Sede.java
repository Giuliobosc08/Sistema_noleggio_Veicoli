import java.util.ArrayList;

public class Sede {
    private String nome;
    private ArrayList <Veicolo> veicoli;

    public Sede(String nome) {
        this.nome = nome;
        veicoli = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    void aggiungiVeicolo(Veicolo v){
        veicoli.add(v);
    }

    ArrayList <Veicolo> getVeicoli(){
        return veicoli;
    }

    @Override
    public String toString() {
        return "Sede{" +
                "nome='" + nome + '\'' +
                ", veicoli=" + veicoli +
                '}';
    }
}
