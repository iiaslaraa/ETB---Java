package ModeloAssociacao_Funcionario;
public class Formacao {
    private String descricao;
    private InstituicaoEnsino instituicaoEnsino;

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public InstituicaoEnsino getInstituicaoEnsino() {
        return instituicaoEnsino;
    }

    public void setInstituicaoEnsino(InstituicaoEnsino instituicaoEnsino) {
        this.instituicaoEnsino = instituicaoEnsino;
    }
    //Construtor
    public Formacao(String descricao, InstituicaoEnsino instituicaoEnsino){
        this.descricao = descricao;
        this.instituicaoEnsino = instituicaoEnsino;
    }
    public String toString(){
        return  "\n ------   FORMAÇÃO  ------" +
                "\n Descrição:" + getDescricao() +
                "\n -------------------------" +
                "" + getInstituicaoEnsino();
    }
}
