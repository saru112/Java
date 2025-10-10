package Slip1;
@FunctionalInterface
interface sqr{
	abstract int square(int x);
	
}
public class Slip10_1 implements sqr {

	public static void main(String[] args) {
		sqr sq=(x)->x*x*x;
		System.out.println(sq.square(10));
		
	}

	@Override
	public int square(int x) {
		// TODO Auto-generated method stub
		return 0;
	}

	
	

}
