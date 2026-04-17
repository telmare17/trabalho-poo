public abstract class Pessoa {
    private String nome;
    private String identificador;

    public Pessoa(String nome, String identificador) {
        setNome(nome);
        setIdentificador(identificador);
    }

    public String getNome() { return nome; }

    public void setNome(String nome) {
        if (nome != null && !nome.trim().isEmpty()) {
            this.nome = nome;
        } else {
            System.out.println("Erro: Nome não pode ser vazio.");
        }
    }

    public String getIdentificador() { return identificador; }

    public void setIdentificador(String identificador) {
        if (identificador != null && !identificador.trim().isEmpty()) {
            this.identificador = identificador;
        } else {
            System.out.println("Erro: Identificador não pode ser vazio.");
        }
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("ID: " + identificador);
    }

    public abstract void apresentar();
}