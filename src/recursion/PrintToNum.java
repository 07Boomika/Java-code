package recursion;

public class PrintToNum {
	
    void forward(int n) {
        if (n == 1) {
            System.out.println(n);
            return;
        }
        forward(n - 1);  //tree recursion
        System.out.println(n);
    }

    public static void main(String[] args) {
    	PrintToNum p= new PrintToNum();
        p.forward(5);  
    }
}


