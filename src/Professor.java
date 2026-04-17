public class Professor extends Pessoa {
    private String disciplina;

    public Professor(String nome, String identificador, String disciplina) {
        super(nome, identificador);
        this.disciplina = disciplina;
    }

    public void setDisciplina(String disciplina) { this.disciplina = disciplina; }
    public String getDisciplina() { return disciplina; }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Disciplina: " + disciplina);
    }

    @Override
    public void apresentar() {
        System.out.println("Olá, meu nome é " + getNome() + " e sou professor(a) de " + disciplina + ".");
    }
}