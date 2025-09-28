package unit5;

import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class MainApp {
    private static final Scanner scanner = new Scanner(System.in);

    private static final VenueService venueService = new VenueService();
    private static final EventService eventService = new EventService();
    private static final BookingService bookingService = new BookingService();

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            System.out.println("\n===== Event Management System =====");
            System.out.println("1. Add Venue & Seats");
            System.out.println("2. Add Event");
            System.out.println("3. Display Events & Availability");
            System.out.println("4. Book Seat");
            System.out.println("5. Cancel Booking");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume leftover newline

            switch (choice) {
                case 1 -> addVenue();
                case 2 -> addEvent();
                case 3 -> displayEvents();
                case 4 -> bookSeat();
                case 5 -> cancelBooking();
                case 6 -> {
                    running = false;
                    System.out.println("Exiting... Goodbye!");
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void addVenue() {
        System.out.print("Enter Venue Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Total Seats: ");
        int totalSeats = scanner.nextInt();
        scanner.nextLine();

        Venue venue = new Venue(UUID.randomUUID().toString(), name, totalSeats);
        venueService.addVenue(venue);

        System.out.println("✅ Venue added successfully: " + venue.getName());
    }

    private static void addEvent() {
        System.out.print("Enter Event Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Venue ID: ");
        String venueId = scanner.nextLine();

        System.out.print("Enter Date & Time (yyyy-MM-dd HH:mm): ");
        String dateTimeStr = scanner.nextLine();
        LocalDateTime dateTime = LocalDateTime.parse(dateTimeStr, formatter);

        Venue venue = venueService.getVenueById(venueId);
        if (venue == null) {
            System.out.println("❌ Venue not found!");
            return;
        }

        Event event = new Event(UUID.randomUUID().toString(), name, venue, dateTime);
        eventService.addEvent(event);

        System.out.println("✅ Event added successfully: " + event.getName());
    }

    private static void displayEvents() {
        for (Event event : eventService.getAllEvents()) {
            System.out.println(event);
            venueService.displaySeatAvailability(event.getVenue());
        }
    }

    private static void bookSeat() {
        System.out.print("Enter Event ID: ");
        String eventId = scanner.nextLine();
        Event event = eventService.getEventById(eventId);

        if (event == null) {
            System.out.println("❌ Event not found!");
            return;
        }

        System.out.print("Enter Seat Number: ");
        int seatNumber = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Customer Name: ");
        String customerName = scanner.nextLine();
        Customer customer = new Customer(UUID.randomUUID().toString(), customerName);

        try {
            Booking booking = bookingService.bookSeat(event, seatNumber, customer);
            System.out.println("✅ Booking Confirmed: " + booking);
        } catch (SeatUnavailableException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    private static void cancelBooking() {
        System.out.print("Enter Booking ID: ");
        String bookingId = scanner.nextLine();

        boolean cancelled = bookingService.cancelBooking(bookingId);
        if (cancelled) {
            System.out.println("✅ Booking Cancelled Successfully");
        } else {
            System.out.println("❌ Booking not found!");
        }
    }
}
