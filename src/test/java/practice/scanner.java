package practice;

import java.util.Scanner;

public class scanner {

	public static void main(String[] args) {

		String word, wording, concate;
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter the word");
		word = scan.nextLine();
		
		System.out.println("Enter the another word");
		wording = scan.nextLine();
		
		concate = word + wording;
		
		System.out.println(concate);
		scan.close();
	}

}
