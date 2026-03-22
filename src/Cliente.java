public class Cliente {
    private String codiceFiscale;
    private String nome;
    private String patente;

    public Cliente(String codiceFiscale, String nome, String patente){
        this.codiceFiscale = codiceFiscale;
        this.nome = nome;
        this.patente = patente;
    }

    public String getCodiceFiscale() {
        return codiceFiscale;
    }

    public void setCodiceFiscale(String codiceFiscale) {
        this.codiceFiscale = codiceFiscale;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "codiceFiscale='" + codiceFiscale + '\'' +
                ", nome='" + nome + '\'' +
                ", patente='" + patente + '\'' +
                '}';
    }
}
