package model;

public class Tour {
    private int id;
    private String tourName;
    private String destination;
    private double price;
    private int availableSlots;

    public Tour(int id, String tourName, String destination, double price, int availableSlots) {
        this.id = id;
        this.tourName = tourName;
        this.destination = destination;
        this.price = price;
        this.availableSlots = availableSlots;
    }

    public int getId() { return id; }
    public String getTourName() { return tourName; }
    public String getDestination() { return destination; }
    public double getPrice() { return price; }
    public int getAvailableSlots() { return availableSlots; }

    @Override
    public String toString() {
        return id + ". " + tourName + " | " + destination + " | ₹" + price + " | Slots: " + availableSlots;
    }
}
