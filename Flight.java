import java.util.ArrayList;
import java.util.Scanner;

class Flight {
    String name;
    String destination;
    String departureTime;
    String arrivalTime;
    float price;
    int seat;

    static ArrayList<Flight> flights = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    Flight() {
    }
    Flight(String name, String destination, String departureTime, String arrivalTime, float price, int seat) {

        this.name = name;
        this.destination = destination;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
        this.seat = seat;
    }

    public void addFlight() {
        System.out.print("Flight Name : ");
        String f = sc.nextLine();
        System.out.print("Destination : ");
        String d = sc.nextLine();
        System.out.print("Departure Time : ");
        String de = sc.nextLine();
        System.out.print("Arrival Time : ");
        String ar = sc.nextLine();
        System.out.print("Price (per seat) : ");
        float pr = sc.nextFloat();
        System.out.print("Available Seats : ");
        int se = sc.nextInt();
        sc.nextLine();

        flights.add(new Flight(f, d, de, ar, pr, se));
        System.out.println("Flight Added Successfully ");
        System.out.println();
    }

    public void removeFlight() {
        viewFlights();
        if (flights.isEmpty()) {
            return;
        }
        System.out.print("Enter Flight Number To Remove : ");
        int index = sc.nextInt();
        sc.nextLine();

        if (index >= 1 && index <= flights.size()) {
            flights.remove(index - 1);
            System.out.println("Flight Removed Successfully ");
            System.out.println();
        }
        else {
            System.out.println("Invalid Flight Number ");
            System.out.println();
        }
    }

    public void viewFlights() {
        if (flights.isEmpty()) {
            System.out.println("No Flights Available ");
            System.out.println();
            return;
        }
        System.out.println("...............FLIGHT LIST...................");
        System.out.println();

        for (int i=0;i<flights.size();i++){

            Flight f = flights.get(i);
            System.out.println("Flight Number : " + (i + 1));
            System.out.println("Flight Name : " + f.name);
            System.out.println("Destination : " + f.destination);
            System.out.println("Departure : " + f.departureTime);
            System.out.println("Arrival : " + f.arrivalTime);
            System.out.println("Price (per Seat) : " + f.price);
            System.out.println("Seats : " + f.seat);
            System.out.println(".................................");
        }
        System.out.println();
    }

    public void updateFlight() {
        viewFlights();
        if (flights.isEmpty()) {
            return;
        }
        System.out.print("Enter Flight Number To Update : ");
        int index = sc.nextInt();
        sc.nextLine();
        if (index >=1 && index <=flights.size()) {
            Flight f= flights.get(index - 1);
            System.out.print("New Flight Name : ");
            f.name=sc.nextLine();
            System.out.print("New Destination : ");
            f.destination=sc.nextLine();
            System.out.print("New Departure Time : ");
            f.departureTime=sc.nextLine();
            System.out.print("New Arrival Time : ");
            f.arrivalTime=sc.nextLine();
            System.out.print("New Price : ");
            f.price=sc.nextFloat();
            System.out.print("New Seats : ");
            f.seat=sc.nextInt();
            sc.nextLine();
            System.out.println("Flight Updated Successfully");
            System.out.println();
        }
        else {
            System.out.println("Invalid Flight Number!!!");
            System.out.println();
        }
    }
}

