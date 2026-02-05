import acsse.csc2a.MorseCodeConverter;
import java.util.Scanner;

public class Main{
	public static void main(String[] args){
		 Scanner scanner = new Scanner(System.in);
        MorseCodeConverter converter = new MorseCodeConverter();

        System.out.println("Would you like to encode a message (Y) or decode (N)?");
        String choice = scanner.nextLine().trim();

        if (choice.equalsIgnoreCase("Y")) {
            System.out.println("Please enter message to encode:");
            String message = scanner.nextLine();
            String result = converter.encode(message);
            System.out.println("Encoded Message:");
            System.out.println("_________________________________");
            System.out.println(result);
            System.out.println("_________________________________");
        } else {
            System.out.println("Please enter message to decode (use spaces between Morse Code letters):");
            String code = scanner.nextLine();
            String result = converter.decode(code);
            System.out.println("Decoded Message:");
            System.out.println("_________________________________");
            System.out.println(result);
            System.out.println("_________________________________");
        }
        scanner.close();
    }
}