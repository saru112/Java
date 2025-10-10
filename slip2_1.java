package Slip1;

public class slip2_1 {

	public static void main(String[] args) {
		
		String fname=args[0];
		
		String Lastname=args[1];
		float weigth=Float.parseFloat(args[2]);
		float height=Float.parseFloat(args[3]);
		float BMI=(weigth*100)/(height*height);
		System.out.println("Name:"+fname+"\t"+Lastname);
		System.out.println("BMI"+BMI);
		
		// TODO Auto-generated method stub

	}

}
