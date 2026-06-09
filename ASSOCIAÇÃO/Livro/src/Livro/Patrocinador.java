package Livro;
public class Patrocinador {
    private String nome;
    private Endereco endereco;
    private Editora editora;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public Editora getEditora() {
        return editora;
    }

    public void setEditora(Editora editora) {
        this.editora = editora;
    }
    //Construtor
    public Patrocinador(String nome, Endereco endereco, Editora editora){
        this.nome = nome;
        this.endereco = endereco;
        this.editora = editora;
    }
    public String toString(){
        return "\n _______________________" +
               "\n ---- PATROCINADOR ----" +
               "\n Nome:" + getNome()+
               "\n " + getEndereco()+
               "\n _______________________" +
               "\n " + getEditora();
    }
}
