package basics.oopomodeling.objectinteraction;

public class car {
	
	private engine engine;	
	
	private String brand;
	
	public car(engine engine, String brand) {
		this.engine = engine;
		this.brand = brand;
		
	}
	
	void startcar() {
		engine.start();
	}
	
	void stopcar() {
		engine.stop();

	}
}
