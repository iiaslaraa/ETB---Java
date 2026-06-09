package Livro;
public class TestaLivro {
    public static void main(String[] args) {
       Livro L = new Livro("Água Viva",88, 
               new Edicao (1, 2020, 
                    new Patrocinador ("Rocco", 
                        new Endereco ("Rua Rodrigo Silva", 26), 
                            new Editora ("2020", "Rocco", 
                                new Endereco("Rio De Janeiro", 43)))));
        System.out.println(L);
    }
    
}
