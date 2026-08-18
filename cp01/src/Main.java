public class Main {

    public static void main(String[] args) {


        Aula aula1 = new Aula();
        aula1.titulo = "Introdução à POO";
        aula1.conteudo = "PDF";

        Curso sistemasDaInformacao = new Curso();
        sistemasDaInformacao.aulas.add(aula1);
        sistemasDaInformacao.descricao = "Melhor curso;";
        sistemasDaInformacao.instrutorResponsavel = "Lucas";

        Aluno aluno1 = new Aluno();
        aluno1.nome = "Isabela";
        aluno1.email = "isabelaalcalde01@gmail.com";

        Turma turma1 = new Turma();
        turma1.sigla = "SI";
        turma1.curso = sistemasDaInformacao;
        turma1.alunos.add(aluno1);

        Progresso porcentagem = new Progresso();
        porcentagem.aluno = aluno1;
        porcentagem.curso = sistemasDaInformacao;
        porcentagem.aulaAtual = aula1;
        porcentagem.aulasAssistidas = 4;

        System.out.println(turma1.alunos.get(0).nome);
        System.out.println(turma1.curso);


    }

}

