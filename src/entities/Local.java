package entities;

public class Local {
    private String nome;
    private Number capacidade;
    private String endereco;
    private boolean ehAoArLivre;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Number getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(Number capacidade) {
        this.capacidade = capacidade;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public boolean isEhAoArLivre() {
        return ehAoArLivre;
    }

    public void setEhAoArLivre(boolean ehAoArLivre) {
        this.ehAoArLivre = ehAoArLivre;
    }
}
