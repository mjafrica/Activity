package ph.com.bpi.hello;

public class MSExcelM2Act5 extends ProgramM2Act5 {
		
		public MSExcelM2Act5(String name) {
			this.setName(name);   
		}
		
		@Override
		public void run() {
			String message = "Opening MS Excel...";
			this.setIsRunning(true);  
			
			System.out.println(message);
		}
		
		@Override
		public void stop() {
			String message = "Stopping MS Excel...";
			this.setIsRunning(false);   
			
			System.out.println(message);
		}
	}