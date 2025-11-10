package ui;

import dao.BookingDAO;
import dao.CustomerDAO;
import dao.TourDAO;
import model.Booking;
import model.Customer;
import model.Tour;

import java.util.List;
import java.util.Scanner;

public class MainMenu {
    static Scanner sc = new Scanner(System.in);
    static CustomerDAO cdao = new CustomerDAO();
    static TourDAO tdao = new TourDAO();
    static BookingDAO bdao = new BookingDAO();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== TOUR MANAGEMENT SYSTEM ===");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Admin Menu");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int ch = -1;
            try {
                ch = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number.");
                continue;
            }

            switch (ch) {
                case 1 -> register();
                case 2 -> login();
                case 3 -> adminMenu();
                case 4 -> {
                    System.out.println("Thank you for using Tour Management System!");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    static void register() {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();
        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();
        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        Customer c = new Customer(0, name, email, phone, pass);
        if (cdao.registerCustomer(c))
            System.out.println("Registration Successful!");
        else
            System.out.println("Registration Failed! (maybe email already used)");
    }

    static void login() {
        System.out.print("Enter Email: ");
        String email = sc.nextLine();
        System.out.print("Enter Password: ");
        String pass = sc.nextLine();
        Customer c = cdao.login(email, pass);
        if (c != null) customerMenu(c);
        else System.out.println("Invalid credentials!");
    }

    static void customerMenu(Customer c) {
        while (true) {
            System.out.println("\nWelcome, " + c.getName());
            System.out.println("1. View Tours");
            System.out.println("2. Book a Tour");
            System.out.println("3. View My Bookings");
            System.out.println("4. Logout");
            System.out.print("Enter choice: ");
            int ch = -1;
            try {
                ch = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number.");
                continue;
            }

            switch (ch) {
                case 1 -> viewTours();
                case 2 -> bookTour(c);
                case 3 -> viewMyBookings(c);
                case 4 -> { return; }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    static void viewTours() {
        List<Tour> tours = tdao.getAllTours();
        if (tours.isEmpty()) System.out.println("No tours available!");
        else tours.forEach(System.out::println);
    }

    static void bookTour(Customer c) {
        viewTours();
        System.out.print("Enter Tour ID to book: ");
        int tid;
        try {
            tid = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid Tour ID!");
            return;
        }
        Tour t = tdao.getTourById(tid);
        if (t == null) {
            System.out.println("Invalid Tour ID!");
            return;
        }

        System.out.print("Enter number of people: ");
        int n;
        try {
            n = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number!");
            return;
        }

        if (n <= 0) {
            System.out.println("Number of people must be >= 1");
            return;
        }
        if (n > t.getAvailableSlots()) {
            System.out.println("Not enough slots available. Available: " + t.getAvailableSlots());
            return;
        }

        double total = n * t.getPrice();

        Booking b = new Booking(0, c.getId(), t.getId(), java.time.LocalDate.now().toString(), n, total);
        boolean booked = bdao.createBooking(b);
        if (booked) {
            // reduce available slots
            tdao.reduceSlots(t.getId(), n);
            System.out.println("Booking confirmed for " + t.getTourName() + " (Total ₹" + total + ")");
        } else {
            System.out.println("Booking failed!");
        }
    }

    static void viewMyBookings(Customer c) {
        List<Booking> list = bdao.getBookingsByCustomer(c.getId());
        if (list.isEmpty()) System.out.println("No bookings found!");
        else {
            System.out.println("Your Bookings:");
            list.forEach(b ->
                    System.out.println("Booking ID: " + b.getId() +
                            " | Tour ID: " + b.getTourId() +
                            " | Date: " + b.getBookingDate() +
                            " | People: " + b.getNoOfPeople() +
                            " | Amount: ₹" + b.getTotalAmount()));
        }
    }

    static void adminMenu() {
        System.out.print("Enter Admin Password: ");
        String pwd = sc.nextLine();
        if (!pwd.equals("admin123")) {
            System.out.println("Incorrect Password!");
            return;
        }

        while (true) {
            System.out.println("\n=== ADMIN MENU ===");
            System.out.println("1. Add Tour");
            System.out.println("2. View All Tours");
            System.out.println("3. Back");
            System.out.print("Enter choice: ");
            int ch;
            try {
                ch = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number.");
                continue;
            }

            switch (ch) {
                case 1 -> addTour();
                case 2 -> viewTours();
                case 3 -> { return; }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    static void addTour() {
        System.out.print("Enter Tour Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Destination: ");
        String dest = sc.nextLine();
        System.out.print("Enter Price: ");
        double price;
        try {
            price = Double.parseDouble(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid price!");
            return;
        }
        System.out.print("Enter Available Slots: ");
        int slots;
        try {
            slots = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number!");
            return;
        }

        Tour t = new Tour(0, name, dest, price, slots);
        if (tdao.addTour(t))
            System.out.println("Tour added successfully!");
        else
            System.out.println("Failed to add tour!");
    }
}
