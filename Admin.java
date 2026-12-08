class Admin extends User {
    private final int adminID = 2133394453;
    private final String secretPassword = "CSE2026";
    private boolean isAdminLoggedIn = false;

    Flight f = new Flight();
    public boolean adminLogin() {
        System.out.print("Enter Admin ID : ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Admin Secret Password : ");
        String pass = sc.nextLine();
        if (id == adminID && pass.equals(secretPassword)) {
            isAdminLoggedIn = true;
            System.out.println("Admin Login Successful.");
            System.out.println();
            return true;
        }
        else {
            System.out.println("Wrong Admin ID or Password!!!!");
            System.out.println();
            return false;
        }

    }

    public void adminMenu() {
        int ch;
        do {
            System.out.println("...................ADMIN MENU....................");
            System.out.println("1. Admin Login");
            System.out.println("2. Add Flight");
            System.out.println("3. View Flights");
            System.out.println("4. Remove Flight");
            System.out.println("5. Update Flight");
            System.out.println("6. Logout");
            System.out.println("7. Exit");
            System.out.print("Enter Choice (1,2,3, ...) : ");

            ch = sc.nextInt();
            sc.nextLine();
            switch (ch) {
                case 1:
                    adminLogin();
                    break;
                case 2:
                    if (isAdminLoggedIn) {
                        f.addFlight();
                    }
                    else {
                        System.out.println("Please Login As an Admin First!");
                        System.out.println();
                    }
                    break;
                case 3:
                    f.viewFlights();
                    break;
                case 4:
                    if (isAdminLoggedIn) {
                        f.removeFlight();
                    }
                    else {
                        System.out.println("Please Login As an Admin First!");
                        System.out.println();
                    }
                    break;
                case 5:
                    if (isAdminLoggedIn) {
                        f.updateFlight();
                    }
                    else {
                        System.out.println("Please Login As an Admin First.");
                        System.out.println();
                    }
                    break;
                case 6:
                    isAdminLoggedIn = false;
                    logout();
                    break;
                case 7:
                    System.out.println("Exiting Admin Menu...");
                    break;
                default:
                    System.out.println("Invalid Choice");
            }
        }
        while (ch != 7);
    }


}