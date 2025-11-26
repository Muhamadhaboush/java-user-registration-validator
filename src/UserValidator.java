
public class UserValidator {

	
    public static boolean isValidUsername(String username) {
        if (username == null || username.trim().isEmpty()) {
            System.out.println("Error: Username cannot be empty.");
            return false;
        }
        if (username.length() < 5) {
            System.out.println("Error: Username must be at least 5 characters long.");
            return false;
        }
        if (!username.matches("^[a-zA-Z0-9]+$")) {
            System.out.println("Error: Username can only contain letters and numbers.");
            return false;
        }
        return true;
    }

   
    public static boolean isValidPassword(String password) {
        if (password == null || password.length() < 8) {
            System.out.println("Error: Password must be at least 8 characters long.");
            return false;
        }
       
        if (!password.matches(".*[A-Z].*")) {
            System.out.println("Error: Password must contain at least one uppercase letter.");
            return false;
        }
       
        if (!password.matches(".*[0-9].*")) {
            System.out.println("Error: Password must contain at least one number.");
            return false;
        }
        return true;
    }
}
