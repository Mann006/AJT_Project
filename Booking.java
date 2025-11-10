package model;

public class Booking {
    private int id;
    private int customerId;
    private int tourId;
    private String bookingDate;
    private int noOfPeople;
    private double totalAmount;

    public Booking(int id, int customerId, int tourId, String bookingDate, int noOfPeople, double totalAmount) {
        this.id = id;
        this.customerId = customerId;
        this.tourId = tourId;
        this.bookingDate = bookingDate;
        this.noOfPeople = noOfPeople;
        this.totalAmount = totalAmount;
    }

    public int getId() { return id; }
    public int getCustomerId() { return customerId; }
    public int getTourId() { return tourId; }
    public String getBookingDate() { return bookingDate; }
    public int getNoOfPeople() { return noOfPeople; }
    public double getTotalAmount() { return totalAmount; }
}
