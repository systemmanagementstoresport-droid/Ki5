package Bai2_lab2;

public class JUnitMessage {
	
	private String message;
	
	public JUnitMessage(String message) {
		this.message=message;
	}
	public String printMessage(String message) {
        return message;
    }
	public String printMessageNew(String message) {
		message = "hi"+message;
		System.out.println(message);
		return message;
		
	}
	

}
