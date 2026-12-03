package basics.oopomodeling.objectinteraction;

public class engine {

    // The car class has an Engine property

    public int horsepower;

    private boolean isRunning = false;
    
    public engine(int horse, boolean isRunning) {
    	horsepower = horse;
    	this.isRunning = isRunning;
    }

    public void start() {

        isRunning = true;

        System.out.println("The engine is started");
    }

    void stop() {

        isRunning = false;
    }

    public boolean isRunning() {

        return isRunning;
    }
}