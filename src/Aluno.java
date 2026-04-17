public class Aluno extends Pessoa {
    private String curso;

    public Aluno(String nome, String identificador, String curso) {
        super(nome, identificador);
        this.curso = curso;
    }

    public void setCurso(String curso) { this.curso = curso; }
    public String getCurso() { return curso; }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Curso: " + curso);
    }

    @Override
    public void apresentar() {
        System.out.println("Olá, meu nome é " + getNome() + " e sou aluno(a) de " + curso + ".");
    }
}