public class Main {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno("Ana Lima", 1001, 8.0, 7.5);
        Aluno aluno2 = new Aluno("Bruno Costa", 1002, 4.0, 5.0);

        aluno1.exibirDados();
        aluno2.exibirDados();

        aluno2.setNota1(7.0);
        aluno2.setNota2(6.5);
        aluno2.setNome("Bruno Costa Silva");

        System.out.println("Depois da alteração:");
        aluno2.exibirDados();

        aluno1.setNota1(15.0);
        System.out.println("Nota 1 da Ana continua: " + aluno1.getNota1());
    }
}
