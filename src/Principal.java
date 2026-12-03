public class Principal {
    static void main() {

        // Instanciação dos objetos e validação dos atributos
        Aluno aluno1 = new Aluno();
        aluno1.nome = "Levi";
        aluno1.curso = "Analise e Desenvolvimento de Sistemas";
        aluno1.matricula = 77529822;

        Professor professor1 = new Professor();
        professor1.nome = "Yves";
        professor1.especialidade = "Programação Java";
        professor1.registro = 40027752;

        Curso curso1 = new Curso();
        curso1.cargaHoraria = "48 horas";
        curso1.codigo = 202227;
        curso1.nome = "ADS (Análise e Desenvolvimento de Sistemas)";

        System.out.println("Exibindo dados do aluno: \n" + aluno1.toString());
        System.out.println();
        System.out.println("Exibindo dados do professor: \n" + professor1.toString());
        System.out.println();
        System.out.println("Dados do curso: \n" + curso1.toString());

    }
}
