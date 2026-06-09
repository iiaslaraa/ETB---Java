package ModeloHeranca_2026;
public class TesteProduto {
    public static void main(String[] args) {
        PaoDeSal PS = new PaoDeSal("05/03/2026","15/03/2026", 123, "2h", 3, 2.0);
        System.out.println(PS);
        
        PaoRecheado PR = new PaoRecheado("05/02/2026", "15/02/2026", 122, "2h","Pão Francês", "Chocolate");
        System.out.println(PR);
        
        Bolo B = new Bolo("25/05/2026", "18/06/2026", 321, "Bolo de Chocolate",2.0, 25.0);
        System.out.println(B);
        
        SalgadoAssado SA = new SalgadoAssado("30/05/2026", "20/06/2026", 345, "Salgado de Pizza", 2.0, 5.0);
        System.out.println(SA);
        
        SalgadoFrito SF = new SalgadoFrito("04/05/2026", "12/05/2026", 435, "Salgado de Queijo", 3.0, "Massa Salgada");
        System.out.println(SF);
        
    }
    
}
