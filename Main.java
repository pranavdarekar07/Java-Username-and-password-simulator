import java.util.Scanner;

public class Main {
    public static void main(){
        Scanner scanner = new Scanner(System.in);

        String username,password;

        System.out.print("Username : ");
        username = scanner.nextLine().toLowerCase().trim();

        System.out.print("Password : ");
        password = scanner.nextLine();

        System.out.println("Finding the perfect password ");

        // Check is username and password is Empty
        if (username.isEmpty() || password.isEmpty()) {
            System.out.println("Username or password cannot be empty.");

        }
        //Username == password check
        else if (username.equalsIgnoreCase(password)) {
            System.out.println("Username and password cannot be same.");
        }
        //Length of Password is more than 8
        else if (password.length() <= 8) {
            System.out.println("Password should be greater than 8 character");
        }
        //check if the password contain any space from starting or ending
        else if (password.charAt(0) == ' ' || password.charAt(password.length()-1) == ' ') {
            System.out.println("Password can not used 'space' in first and last.");
        }

        //All clear
         else {
            System.out.printf("Your Username is %s and Password is %s ",username,password);
        }

        scanner.close();
    }
}