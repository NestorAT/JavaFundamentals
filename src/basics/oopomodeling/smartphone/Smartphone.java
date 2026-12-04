package basics.oopomodeling.smartphone;

public class Smartphone {
    private String modelo;
    private Bateria bateria; 

    public Smartphone(String modelo, Bateria bateria) {
        this.modelo = modelo;
        this.bateria = bateria;
    }

    public void usarApp(int minutos) {
        System.out.println("Usando aplicación en " + modelo + " durante " + minutos + " minutos...");
        bateria.consumir(minutos / 2);
    }

    public void enchufarCargador() {
        System.out.println("Cargando " + modelo + "...");
        bateria.cargar();
    }

    public String verEstado() {
        return "Dispositivo: " + modelo + " | Batería: " + bateria.getPorcentaje() + "%";
    }
}
