package modeloheranca_extra;
public class TesteTransporte {
    public static void main(String[] args) {
        
       Carro C = new Carro("Elétrico", "Gasolina", "123ENS", 2009, "BYD", 4);
       System.out.println(C);
       
       CaminhaoVUC CV = new CaminhaoVUC("Veículo Urbando De Carga", "Diesel", "UVJ274", 2014,"Azul", "Mercedes Benz",4);
       System.out.println(CV);
        
       TremDeCarga TC = new TremDeCarga("Minerais", "Etanol", "Carga", 15000.0,14.0,15.0,"Carga Pesada", 10000.0);
       System.out.println(TC);
       
       Metro M = new Metro("Metro", "Energia Elétrica", "De pessoas", 5.40, 2600);
       System.out.println(M);
        
       Aereo A = new Aereo("Aéreo", "Querosene", 800, 800);
       System.out.println(A);
       
    }
    
}
