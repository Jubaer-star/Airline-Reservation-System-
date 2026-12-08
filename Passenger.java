import java.util.ArrayList;

class Passenger extends User {
    private String passportNO;
    private String phone;

    ArrayList<Booking> mybooking = new ArrayList<>();

    Flight f = new Flight();
    public void bookTicket() {
        if (email == null) {
            System.out.println("Please Register & Login First .");
            System.out.println();
            return;
        }
        f.viewFlights();
        System.out.print("Enter Passport Number : ");
        passportNO = sc.nextLine();
        System.out.print("Enter Phone Number : ");
        phone = sc.nextLine();
        System.out.print("Enter Destination : ");
        String destination = sc.nextLine();
        boolean found = false;
        for (Flight fl : Flight.flights) {
            if (fl.destination.equalsIgnoreCase(destination)) {
                found = true;
                if (fl.seat > 0) {

                    System.out.print("Enter Seat ID ( 3 to 5 digit) : ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    Seat s = new Seat(id);
                    Booking b = new Booking(s,fl);

                    double amount=s.calculatePrice(fl);
                    Payment p =new Payment(amount,"CARD");
                    p.processPayment();

                    b.createBooking(this,fl);
                    b.confirmBooking();
                    mybooking.add(b);

                    System.out.println("Ticket Booked Successfully");
                    System.out.println("Flight : " + fl.name);
                    System.out.println("Destination : " + fl.destination);
                    System.out.println("Remaining Seats : " + fl.seat);
                    System.out.println();
                }
                else {
                    System.out.println("No Seats Available");
                    System.out.println();
                }
                break;
            }
        }
        if (!found) {
            System.out.println("Flight Not Found");
            System.out.println();
        }
    }

    public void viewMyBooking(){
        if(mybooking.isEmpty()){
            System.out.println("You still not book any flight [-_-] ");
            System.out.println();
        }
        System.out.println("............My Booking............");
        for(Booking b:mybooking){
            b.viewBooking();
        }
    }

    public void cancelMyBooking(){
        if(mybooking.isEmpty()){
            System.out.println("You still not book any flight [-_-] ");
            System.out.println();
        }
        for(int i=0;i<mybooking.size();i++){
            System.out.println("Booking " +(i+1));
            mybooking.get(i).viewBooking();
        }
        System.out.print("Enter Booking Number To Cancel : ");
        int index = sc.nextInt();
        sc.nextLine();
        if(index>=1 && index<=mybooking.size()){

            Booking b = mybooking.get(index-1);
            b.cancelBooking();
            mybooking.remove(index-1);

        }
        else{
            System.out.println("Invalid Booking Number!");
        }

    }

    public void passengerMenu() {
        int ch;
        do {
            System.out.println("....................PASSENGER MENU..................");
            System.out.println("1. Passenger Register");
            System.out.println("2. Passenger Login");
            System.out.println("3. View All Flights");
            System.out.println("4. Book Ticket");
            System.out.println("5. View My Booking Flight ");
            System.out.println("6. Cancel Booking ");
            System.out.println("7. Logout");
            System.out.println("8. Exit");
            System.out.print("Enter Choice : ");
            ch = sc.nextInt();
            sc.nextLine();
            switch (ch) {
                case 1:
                    register();
                    break;
                case 2:
                    login();
                    break;
                case 3:
                    f.viewFlights();
                    break;
                case 4:
                    bookTicket();
                    break;
                case 5:
                    viewMyBooking();
                    break;
                case 6:
                    cancelMyBooking();
                    break;
                case 7:
                    logout();
                    break;
                case 8:
                    System.out.println("Exiting Passenger Menu...");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        }
        while (ch != 8);
    }
}




