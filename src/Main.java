import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Pessoa> sistemaEscolar = new ArrayList<>();

        // Cadastrando 3 alunos
        sistemaEscolar.add(new Aluno("Ana Clara", "2026001", "Informática"));
        sistemaEscolar.add(new Aluno("João Pedro", "2026002", "Engenharia de Software"));
        sistemaEscolar.add(new Aluno("Maria Rita", "2026003", "Redes de Computadores"));

        // Cadastrando 2 professores
        sistemaEscolar.add(new Professor("Carlos Silva", "PROF01", "Banco de Dados"));
        sistemaEscolar.add(new Professor("Daniel Gusmão", "PROF02", "Programação Orientada a Objetos"));

        System.out.println("--- DADOS DO SISTEMA ESCOLAR ---");

        for (Pessoa pessoa : sistemaEscolar) {
            pessoa.exibirDados();
            pessoa.apresentar();
            System.out.println("--------------------------------");
        }
    }
}