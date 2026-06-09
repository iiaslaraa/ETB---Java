package HerancaAssociacao;
public class Juridica extends Pessoa{
    private String cnpj;

    public String getCnpj() {
        return cnpj;
    }

    public void setNome(String cnpj) {
        this.cnpj = cnpj;
    }
    //Construtor
    public Juridica(String nome, Telefone telefone, String cnpj){
        super(nome,telefone);
        this.cnpj = cnpj;
    }
    public String toString(){
        return  "\n ..... PESSOA JURÍDICA ....." +
                "\n Nome:" + getNome() +
                "\n CNPJ:" + getCnpj() +
                "\n >>>>>>   TELEFONE   <<<<<<<" + getTelefone();
    }
}
