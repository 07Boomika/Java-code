package Basicss;
import java.util.HashMap;
import java.util.Scanner;
public class SimpleFrequency {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter a string: ");
	        String str = sc.nextLine();
	        HashMap<Character, Integer> map = new HashMap<>();
	        for (char ch : str.toCharArray()) {
	            if (ch != ' ') { 
	                map.put(ch, map.getOrDefault(ch, 0) + 1);
	            }
	        }
	        System.out.println("Character frequencies:");
	        for (char key : map.keySet()) {
	            System.out.println("'" + key + "' : " + map.get(key));
	        }
	        sc.close();
	    }
	}

