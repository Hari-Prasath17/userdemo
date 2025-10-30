package operators;

public class logical_opertors {
	//logical And operators
	public static void main(String[] args) {
		int age=28;
		boolean hasID = true;
	//check if age >28 and has id
		if(age>20&& hasID) {
			System.out.println("you are allowed to enter");
		}
		else {
			System.out.println("access denied");
		}
	}

}



