
public class InvalidAgeException extends Exception{
	
	private int age;
	
	public InvalidAgeException(int age) {
		super("Age is not Allowed");
		this.age=age;
	}
	public int getAge() {
		return age;
	}
}
