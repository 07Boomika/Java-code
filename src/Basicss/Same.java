package Basicss;
import java.util.Scanner;
public class Same {
	public static void main(String[] args) {
		        String st1 = "ladakh";
		        boolean row1 = true, row2 = true, row3 = true;
		        for (int i = 0; i < st1.length(); i++) {
		            char c = st1.charAt(i);
		            if ("QWERTYUIOPqwertyuiop ".indexOf(c) == -1) {
		                row1 = false;
		            }
		            if ("ASDFGHJKLasdfghjkl ".indexOf(c) == -1) {
		                row2 = false;
		            }
		            if ("ZXCVBNMzxcvbnm ".indexOf(c) == -1) {
		                row3 = false;
		            }
		        }
		        if (row1 || row2 || row3) {
		            System.out.println("same row");
		        } else {
		            System.out.println("Different row");
		        }
		    }
		}
		
import java.util.HashMap;
import java.util.Scanner;

public class SimpleFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Get input from user
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        // Create a HashMap to store character frequencies
        HashMap<Character, Integer> map = new HashMap<>();

        // Loop through each character
        for (char ch : str.toCharArray()) {
            if (ch != ' ') { // skip spaces (optional)
                map.put(ch, map.getOrDefault(ch, 0) + 1);
            }
        }

        // Print the frequency of each character
        System.out.println("Character frequencies:");
        for (char key : map.keySet()) {
            System.out.println("'" + key + "' : " + map.get(key));
        }

        sc.close();
    }
}


