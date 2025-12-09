package ph.com.bpi.hello;

public abstract class ProgramM2Act5 {
	
	private String name;
	private boolean isRunning = false;
	
	public ProgramM2Act5() {}
	
	public ProgramM2Act5(String name) {
		this.name = name;
	}
	
	abstract void run();
	abstract void stop();

	public String getName() {
		return name;
	}

	public void setName(String name) {
        this.name = name;
    }
	
	public boolean getIsRunning() {
		return isRunning;
	}

	public void setIsRunning(boolean isRunning) {
		this.isRunning = isRunning;
	}
}