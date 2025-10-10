package student;

import java.util.Scanner;

class InvalidPass extends Exception{
	 InvalidPass(String msg)
	 {
		 super(msg);
	 }
}
public class Slip11_2 {

	public static void main(String[] args) {
		try {
			Scanner sc = new Scanner(System.in);
			String u_name=sc.next();
			String pass=sc.next();
			if(!(u_name.equals(pass)))
					{
				throw new  InvalidPass("Invalid Passward");
				
					}
		}catch( InvalidPass  e)
		{
			System.out.println(e.getMessage());

	}

}
}
