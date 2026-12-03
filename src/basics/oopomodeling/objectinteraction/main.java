package basics.oopomodeling.objectinteraction;

public class main {

    public static void main(String[] args) {

        engine engine = new engine(1000, false);
        car car = new car(engine, null);
        System.out.println(engine.isRunning());
        car.startcar();
        System.out.println(engine.isRunning());
        car.stopcar();
        System.out.println(engine.isRunning());

    }
}