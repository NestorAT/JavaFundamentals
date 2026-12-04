package basics.oopomodeling.smartphone;

public class TestSmartphone {
    public static void main(String[] args) {
        Bateria miBateria = new Bateria(80);  
        Smartphone miMovil = new Smartphone("Samsung Galaxy S24", miBateria); 
        System.out.println(miMovil.verEstado());      
        miMovil.usarApp(40); 
        System.out.println(miMovil.verEstado());        
        miMovil.enchufarCargador(); 
        System.out.println(miMovil.verEstado());
    }
}