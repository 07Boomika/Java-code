package recursion;

public class Factorial {
	void forward(int n) {
		if(n==1) {
			System.out.println(n);
			return;
		}
		System.out.println(n);//head recursion
		forward(n-1);
	}
	public static void main(String[] args) {
		Factorial f=new Factorial();
		f.forward(5);
	}

}
