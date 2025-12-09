package ph.com.bpi.hello;

public class MyApplicationM2Act5 {

	public static void main(String[] args) {
		ProgramM2Act5 excel = new MSExcelM2Act5("MS Excel");
		ProgramM2Act5 word = new MSWordM2Act5("MS Word");
		
		runProgram(excel);
		runProgram(word);
		
		checkProgramStatus(excel);
		checkProgramStatus(word);
		
		stopProgram(excel);
		stopProgram(word);
		
		checkProgramStatus(excel);
		checkProgramStatus(word);
		
	}
	
	private static void runProgram(ProgramM2Act5 executableProgram) {
		
		executableProgram.run();
		
	}
	
	private static void stopProgram(ProgramM2Act5 executableProgram) {
		
		executableProgram.stop();
	}
	
	private static void checkProgramStatus(ProgramM2Act5 executableProgram) {
		
		if(executableProgram.getIsRunning() ) {
			
			System.out.println("Program " + executableProgram.getName() + " is running. ");
			
		} else {
			
			System.out.println("Program " + executableProgram.getName() + " is stopped. ");
		}
		
	}


}