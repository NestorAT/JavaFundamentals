package basics.oopomodeling.smartphone;

public class Bateria {
    private int porcentaje;
    private boolean cargando;

    public Bateria(int porcentaje) {
        this.porcentaje = porcentaje;
        this.cargando = false;
    }

    public void consumir(int cantidad) {
        if (porcentaje - cantidad >= 0) {
            porcentaje -= cantidad;
        } else {
            porcentaje = 0;
        }
    }

    public void cargar() {
        cargando = true;
        porcentaje = 100;
    }

    public int getPorcentaje() {
        return porcentaje;
    }

    public boolean isCargando() {
        return cargando;
    }
}
