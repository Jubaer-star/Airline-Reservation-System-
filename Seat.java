class Seat{
    private int seatID;
    private boolean isOccupied;
    Seat(int seatID){
        this.seatID=seatID;
        isOccupied = false;
    }
    public int getSeatID(){
        return seatID;
    }
    public boolean isOccupied() {
        return isOccupied;
    }
    public void setOccupied(boolean occupied) {
        isOccupied = occupied;
    }
    public float calculatePrice(Flight flight){
        return  flight.price;

    }

    public void displaySeat(){
        System.out.println("Seat ID : "+seatID);
        System.out.println("Occupied : "+isOccupied);
        System.out.println();

    }

}

