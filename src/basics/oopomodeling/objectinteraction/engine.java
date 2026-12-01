package basics.oopomodeling.objectinteraction;

public class engine {
	//THe car class has an Engine property   
	public int horsepower;
	
	private boolean isRunning = false;
	
	
	public void start ( ) {
		
		isRunning = true;
		
	}
	
	void stop () {
		isRunning = false;
	}

}
