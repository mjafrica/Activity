package ph.com.bpi.hello;

public class MSWordM2Act5 extends ProgramM2Act5 {

	public MSWordM2Act5(String name) {
		this.setName(name);
	}
	
	@Override
	public void run() {
		System.out.println("Opening MS Word...");
		this.setIsRunning(true);  
	}
	
	@Override
	public void stop() {
		System.out.println("Stopping MS Word...");
		this.setIsRunning(false);  
	}
}
