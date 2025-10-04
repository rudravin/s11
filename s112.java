import java.util.Scanner;
class InvalidPasswordException extends Exception {
    public InvalidPasswordException(String message) {
        super(message);
    }
}
class EmailId {
    String uname, password;

    EmailId() {}
    EmailId(String uname, String password) {
        this.uname = uname;
        this.password = password;
    }
}

public class s112{
    public static void main(String[] args) {
        try {
            if (args.length < 2) {
                System.out.println("Usage: java Slip11 <username> <password>");
                return;
            }

            String username = args[0];
            String password = args[1];

            EmailId e = new EmailId(username, password);
            if (!username.equals(password)) {
                throw new InvalidPasswordException("Invalid Password! Username and Password must be same.");
            } else {
                System.out.println("Login Successful");
            }
        }
        catch (InvalidPasswordException ex) {
            System.out.println(ex.getMessage());
        }
        catch (Exception e) {
            System.out.println("An error occurred: " + e);
        }
    }
}
