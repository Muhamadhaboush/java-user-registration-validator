import java.util.Scanner;
public class Main {
	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String username = null;
        String password = null;

        System.out.println("--- User Registration System Started ---");
        
      
        while (username == null) {
            System.out.print("Enter username (min 5 chars, alphanumeric): ");
            String input = scanner.nextLine().trim();

            if (UserValidator.isValidUsername(input)) {
                username = input;
                System.out.println("Username accepted.");
            }
        }

        
        while (password == null) {
            System.out.println("\nEnter password (min 8 chars, must contain uppercase and number): ");
            String input = scanner.nextLine(); 

            if (UserValidator.isValidPassword(input)) {
                password = input;
                System.out.println("Password accepted.");
            }
        }

       
        System.out.println("\n--- Registration Successful! ---");
        System.out.println("Registered User Details (not stored in DB yet):");
        System.out.println("Username: " + username);
        System.out.println("Password: " + "*".repeat(password.length())); 

       
        scanner.close();
    }
}
