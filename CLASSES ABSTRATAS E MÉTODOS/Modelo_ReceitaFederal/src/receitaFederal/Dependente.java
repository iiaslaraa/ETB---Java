package receitaFederal;
public class Dependente {
    private String nome;
    private int codigo;
    private int idade;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }
    //CONSTRUTOR
    public Dependente(String nome, int codigo, int idade) {
        this.nome = nome;
        this.codigo = codigo;
        this.idade = idade;
    }
    public String toString(){
        return  "\n .......... DEPENDENTE ..........." +
                "\n Nome:" + getNome() +
                "\n Código:" + getCodigo() +
                "\n Idade:" + getIdade();
    }
}
