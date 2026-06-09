package escola;
public class Matricula {
    private String data;
    private String status;
    private int id;

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    //Construtor
    public Matricula(String data, String status, int id){
        this.data = data;
        this.status = status;
        this.id = id;
    }
    public String toString(){
        return "\n Data: " + getData()+
                "\n Status: " + getStatus()+
                "\n Identificação: " + getId();
    }
}
