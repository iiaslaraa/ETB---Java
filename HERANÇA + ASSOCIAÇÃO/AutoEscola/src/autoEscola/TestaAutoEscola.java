package autoEscola;
public class TestaAutoEscola {
    public static void main(String[] args) {
        CursoTeorico CT = new CursoTeorico("Matemática", "10/04/2026", "30/04/2026", 20.0,
            new Aluno("Maria", "042.324.739-32", "QS 07"), 
                new DoCursoTeorico("Português", "032.178.938-21", "Carro"), 
                new Escrito("Redação", 
                        new Aluno("João", "382.331.421-32", "QND 21"), 40, 9.0, 
                        new Agendamento(43, "11/04/2026", "10h")), 
                new Teorica("20/04/2026", "Leis Detran"));
            
            System.out.println(CT);
            
        Pratico P = new Pratico("Teste de Placas", 
                new Aluno("Ana", "064.423.482-54", "QNM 3"), "15/04/2026", "Taguating Sul", 10.0, 
                new Agendamento(54, "23/04/2026", "15h"), 
            new FiscalDetran("Josué", 726134-4), 
                new Veiculo("19O1GJ", 2023, "GOL"));
            System.out.println(P);
            
        DeSaude DS = new DeSaude("Psicológico", 
                new Aluno("Cecília", "063.382.847-67", "CNC 6"), "Arthur", 3, 
                new Laudo("09/05/2026", "APROVADO"));
            System.out.println(DS);
            
        Pratica PA = new Pratica("14/05/2026", "16h", "Samambaia Norte", 
                new DeAulaPratica("Teste de Estacionamento", "065.382.687-43", "2 dias"), 
                new Aluno("Gustavo", "076.032.943-42", "QND 5"));
            System.out.println(PA);
    }
    
}
