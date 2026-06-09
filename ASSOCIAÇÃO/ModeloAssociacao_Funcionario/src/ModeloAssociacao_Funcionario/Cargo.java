package ModeloAssociacao_Funcionario;
public class Cargo {
    private String nome;
    private Atribuicao atribuicao;
    private Gratificacao gratificacao;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Atribuicao getAtribuicao() {
        return atribuicao;
    }

    public void setAtribuicao(Atribuicao atribuicao) {
        this.atribuicao = atribuicao;
    }

    public Gratificacao getGratificacao() {
        return gratificacao;
    }

    public void setGratificacao(Gratificacao gratificacao) {
        this.gratificacao = gratificacao;
    }
    //Construtor
    public Cargo(String nome, Atribuicao atribuicao, Gratificacao gratificacao){
        this.nome = nome;
        this.atribuicao = atribuicao;
        this.gratificacao = gratificacao;
    }
    public String toString(){
        return  "\n ........  CARGO  ........" +
                "\n Nome:" + getNome()+
                "\n ........................." +
                "" + getAtribuicao()+
                "\n ........................." +
                "" + getGratificacao();
    }
}
