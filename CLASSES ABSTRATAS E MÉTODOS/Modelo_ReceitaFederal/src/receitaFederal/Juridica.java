package receitaFederal;
public class Juridica extends Pessoa{
    private String cnpj;
    private ParaPessoaJuridica paraPessoaJuridica;

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public ParaPessoaJuridica getParaPessoaJuridica() {
        return paraPessoaJuridica;
    }

    public void setParaPessoaJuridica(ParaPessoaJuridica paraPessoaJuridica) {
        this.paraPessoaJuridica = paraPessoaJuridica;
    }
    //CONSTRUTOR
    public Juridica(String nome, Endereco endereco, String cnpj, ParaPessoaJuridica paraPessoaJuridica) {
        super(nome, endereco);
        this.cnpj = cnpj;
        this.paraPessoaJuridica = paraPessoaJuridica;
    }
    public String toString(){
        return "\n _________________________________" +
                "\n ........ Pessoa JURÍDICA ......." +
                "\n Nome:" + getNome() +
                "\n" + getEndereco() +
                "\n CNPJ:" + getCnpj() +
                "\n" + getParaPessoaJuridica() +
                "\n _________________________________";
    }
}
