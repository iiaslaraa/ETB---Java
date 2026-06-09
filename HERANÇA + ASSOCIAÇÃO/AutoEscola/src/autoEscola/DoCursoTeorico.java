package autoEscola;
public class DoCursoTeorico extends Instrutor{
    private String nomeFormacao;

    public String getNomeFormacao() {
        return nomeFormacao;
    }

    public void setNomeFormacao(String nomeFormacao) {
        this.nomeFormacao = nomeFormacao;
    }
    //Construtor
    public DoCursoTeorico(String nome, String cpf, String nomeFormacao){
        super(nome, cpf);
        this.nomeFormacao = nomeFormacao;
    }
    public String toString(){
        return "\n Nome:" + getNome() +
                "\n CPF:" + getCpf() +
                "\n Nome da Formação:" + getNomeFormacao();
    }
}
