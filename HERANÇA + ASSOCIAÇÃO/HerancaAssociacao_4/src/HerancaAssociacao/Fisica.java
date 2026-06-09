package HerancaAssociacao;
public class Fisica extends Pessoa{
    private String cpf;
    private Profissao profissao;

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public Profissao getProfissao() {
        return profissao;
    }

    public void setProfissao(Profissao profissao) {
        this.profissao = profissao;
    }
    //Construtor
    public Fisica(String nome, Telefone telefone, String cpf, Profissao profissao){
        super(nome, telefone);
        this.cpf = cpf;
        this.profissao = profissao;
    }
    public String toString(){
        return  "\n ...... PESSOA FÍSICA ......" +
                "\n Nome:" + getNome() +
                "\n >>>>>>   TELEFONE   <<<<<<<" + getTelefone() +
                "\n CPF:" + getCpf() +
                "\n >>>>>>>  PROFISSÃO  <<<<<<<" + getProfissao();
    }
}
