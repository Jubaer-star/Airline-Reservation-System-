import java.util.Scanner;

abstract class User {
    protected int userID;
    protected String name;
    protected String email;
    protected String passwordHash;
    protected String role;

    protected Scanner sc = new Scanner(System.in);
    public void register() {
        System.out.print("Enter Name : ");
        name = sc.nextLine();
        System.out.print("Enter Email : ");
        email = sc.nextLine();
        System.out.print("Enter  Password ; ");
        passwordHash = sc.nextLine();
        System.out.println("Registration Successful [>_<] .....");
        System.out.println();
    }

    public boolean login() {
        if (email == null) {
            System.out.println("Please Register First!");
            System.out.println();
            return false;
        }
        System.out.print("Enter Email : ");
        String emails = sc.nextLine();
        System.out.print("Enter Password : ");
        String password = sc.nextLine();
        if (emails.equals(email) && password.equals(passwordHash)) {
            System.out.println("Login Successful [>_<] Welcome " + name);
            System.out.println();
            return true;
        }
        else {
            System.out.println("Invalid Email or Password!");
            System.out.println();
            return false;
        }
    }

    public void logout() {
        System.out.println("LogOut Successfully......");
        System.out.println();
    }

    public void manu() {
        int choice;
        do {
            System.out.println("...............AIRLINE SYSTEM................");
            System.out.println("1. Admin");
            System.out.println("2. Passenger");
            System.out.println("3. Exit");
            System.out.print("Enter Choice (1,2 or 3) : ");

            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    Admin a = new Admin();
                    a.adminMenu();
                    break;
                case 2:

                    Passenger p = new Passenger();
                    p.passengerMenu();
                    break;
                case 3:
                    System.out.println("Exiting System...");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        }
        while (choice != 3);

    }
}
