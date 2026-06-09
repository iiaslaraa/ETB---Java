package escola;
public class TesteEscola {
    public static void main(String[] args) {
        Aluno A = new Aluno("Maria", 19, 
                new Matricula("10/02/2026", "Matrícula ATIVA", 391956), 
                new Disciplina("LTP II", "Presencial"));
        System.out.println(A);
        
        Curso C = new Curso ("Técnico em Informática", 1520, 
                new Professor("Vinícius", "LTP II", 
                        new Escola("Escola Técnica de Brasília", 3901-6767, 
                                new Endereco("QS 7 Qs 07 Lote 02/08", "71966-700"))), 
                                    new Disciplina("Lógica de Programação II", "Presencial"), 
                                        new Turma("3D", "Vespertino", 
                                            new Sala(22, "C")));
        System.out.println(C);
    }
    
}
