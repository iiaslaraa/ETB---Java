package exemploPessoa;
public class Juridica extends Pessoa{
    private String cnpj;

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }
    //Construtor
    public Juridica(String nome, Endereco endereco, String cnpj){
        super (nome, endereco);
        this.cnpj = cnpj;
    }
    public String toString(){
        return "\n >>> Dados da Pessoa Juridica <<<" +
                "\n Nome:" + getNome()+
                "\n CNPJ:" + getCnpj()+
                "\n --- Dados do Endereço da Pessoa Juridica ---" + getEndereco();
    }
}
