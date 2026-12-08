import java.util.Scanner;

class Booking{
    private int bookingID;
    private String status;
    private String seatNumber;
    private Seat seat;
    static int counter=783492;
    private Flight flight;
    Scanner sc = new Scanner(System.in);
    Booking(Seat seat,Flight fl){
        bookingID = counter++;
        status = "Pending ";
        this.seat= seat;
        this.flight=fl;

    }
    public boolean createBooking(Passenger p,Flight fl){
        seat.setOccupied(true);
        if(fl.seat<=0){
            System.out.println(" Sorry No Seat Available now ....");
            System.out.println();
            return false;

        }
        System.out.print("Enter Seat Number  : ");
        seatNumber =sc.nextLine();
        fl.seat--;
        status = "Created";
        System.out.println();

        System.out.println("................Booking Create.............");
        System.out.println("Booking Id : "+bookingID);
        System.out.println("Passenger : "+p.name);
        System.out.println("Flight : "+fl.name);
        System.out.println("Destination : "+fl.destination);
        System.out.println("Seat Number : "+seatNumber);
        System.out.println("Status : " +status);
        System.out.println();
        return true;

    }

    public boolean confirmBooking(){
        if(status.equals("Created")){
            status = "Confirmed";
            System.out.println("Booking Confirmed Successfully ......");
            System.out.println();
            return true;
        }
        System.out.println("Still Booking cannot confirm ");
        System.out.println();
        return false;

    }

    public boolean cancelBooking(){
        seat.setOccupied(false);
        if(status.equals("Cancel")){
            System.out.println("Booking Cancell already.");
            System.out.println();
            return false;
        }
        status = "Cancel";
        flight.seat++;
        System.out.println("Booking cancel done ");
        System.out.println();
        return true;

    }
    public void viewBooking(){
        System.out.println("...........Booking Details..........");
        System.out.println("Booking ID : " +bookingID);
        seat.displaySeat();
        System.out.println("Booking Status : " + status);
        System.out.println();

    }

}