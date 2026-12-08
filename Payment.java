import java.time.LocalDateTime;

class Payment{
    private int paymentID;
    private double amount;
    private String paymentMethod;
    private String paymentStatus;
    private LocalDateTime timestamp;
    static int counter =2026;
    Payment(double amount,String paymentMethod){
        this.amount=amount;
        this.paymentMethod=paymentMethod;
        this.paymentID=counter++;
        this.paymentStatus="Pending";
        this.timestamp=LocalDateTime.now();
    }
    public int getPaymentID() {
        return paymentID;
    }
    public double getAmount() {
        return amount;
    }
    public String getPaymentMethod() {
        return paymentMethod;
    }
    public String getPaymentStatus() {
        return paymentStatus;
    }
    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void processPayment(){
        paymentStatus ="Paid";
        System.out.println();
        System.out.println(".............Payment Success.................");
        System.out.println("Payment ID : "+paymentID);
        System.out.println("Amount  : "+amount);
        System.out.println("Payment Method : "+paymentMethod);
        System.out.println("Payment Status : "+paymentStatus);
        System.out.println("Time : "+timestamp);
        System.out.println();

    }
}