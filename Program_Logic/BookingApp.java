package Program_Logic;

import java.util.Scanner;
import Classes_and_Constructors.Event;
import Encapsulation.Seat;
import Interfaces.Bookable;
import Inheritance_and_Abstraction.RegularSeat;
import Inheritance_and_Abstraction.VipSeat;
import Polymorphism.SeatDisplay;

public class BookingApp {

    // Reads the user's keyboard input throughout the program.
    private static final Scanner sc = new Scanner(System.in);
    // Stores the event details and all seats in the program.
    private static Event event;
    private static Seat[] seats;

    public static void main(String[] args) {
        // Set up the event and seats before showing the menu.
        loadSampleData();

        // Keep showing the menu until the user selects Exit.
        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println(" TICKET BOOKING ");
            System.out.println("[1] View seats");
            System.out.println("[2] Book seats");
            System.out.println("[3] Cancel  booking ");
            System.out.println("[0] Exit");

            // Read the menu choice, then run the matching action.
            int choice = readInt("Choose: ");
            switch (choice) {
                case 1:
                    // Display seat prices and availability.
                    viewSeats();
                    break;
                case 2:
                    // Let the user book one or more open seats.
                    bookSeats();
                    break;
                case 3:
                    // Let the user cancel a booked seat.
                    cancelSeat();
                    break;
                case 0:
                    System.out.println("Thank you!.");
                    // End the menu loop.
                    running = false;
                    break;
                default:
                    // Handle numbers that are not valid menu options.
                    System.out.println("Invalid menu number. Please choose 0-3.");
            }
        }
    }

    // Create the event and all seats used by this program.
    private static void loadSampleData() {
        // Store the event name, date, and start time.
        event = new Event("Avengers Doomsday: Final Showdown", "December 18, 2026", "3:00 PM");
        // Create four VIP seats and eight regular seats.
        seats = new Seat[] {
            new VipSeat("A1", 350.00),
            new VipSeat("A2", 350.00),
            new VipSeat("A3", 350.00),
            new VipSeat("A4", 350.00),
            new RegularSeat("B1", 250.00),
            new RegularSeat("B2", 250.00),
            new RegularSeat("B3", 250.00),
            new RegularSeat("B4", 250.00),
            new RegularSeat("C1", 250.00),
            new RegularSeat("C2", 250.00),
            new RegularSeat("C3", 250.00),
            new RegularSeat("C4", 250.00)
        };
    }

    // Show event details and the current status of every seat.
    private static void viewSeats() {
        System.out.println();
        System.out.println("Event: " + event.getName());
        System.out.println("Date : " + event.getDate() + "   Time: " + event.getTime());
        System.out.println("---------------------------------------------");
        System.out.printf("%-6s %-9s %-13s %s%n", "SEAT", "TYPE", "PRICE", "STATUS");
        // Use the display helper to print each seat's details.
        SeatDisplay.displaySeats(seats);
        System.out.println("---------------------------------------------");
    }

    // Let the user choose seats, then book them and show the total cost.
    private static void bookSeats() {
        // Show availability before asking the user to choose seats.
        viewSeats();
        // Keep the selected seats here until the user finishes choosing.
        Seat[] chosen = new Seat[seats.length];
        int count = 0;

        System.out.println("Enter a seat number (e.g. A1) one at a time. Enter 0 to finish.");
        while (true) {
            System.out.print("Seat number: ");
            // Ignore extra spaces and treat lowercase letters as uppercase.
            String input = sc.nextLine().trim().toUpperCase();

            // The user enters 0 when they have finished selecting seats.
            if (input.equals("0")) {
                break;
            }
            // Look up the seat the user entered.
            Seat found = findSeat(input);
            if (found == null) {
                // Reject seat numbers that are not in the event.
                System.out.println("Seat " + input + " does not exist.");
            } else if (found.isBooked()) {
                // A booked seat cannot be selected again.
                System.out.println("Seat " + input + " is already booked.");
            } else if (isAlreadyChosen(chosen, count, found)) {
                // Do not add the same seat twice to this booking.
                System.out.println("Seat " + input + " is already in this booking.");
            } else {
                // Save this open seat for booking after selection is complete.
                chosen[count++] = found;
                System.out.println("Seat " + input + " added.");
            }
        }

        // Stop if the user did not choose any seats.
        if (count == 0) {
            System.out.println("No seats selected. Nothing was booked.");
            return;
        }

        // Mark every selected seat as booked.
        for (int i = 0; i < count; i++) {
            Bookable bookable = chosen[i];
            bookable.book();
        }
        // Show all bookings currently active for the event.
        printTicketSummary();
    }

    // Cancel one booking if that seat is currently booked.
    private static void cancelSeat() {
        System.out.print("Enter seat number to cancel: ");
        // Normalize the seat number so lowercase input also works.
        String input = sc.nextLine().trim().toUpperCase();
        Seat found = findSeat(input);
        // Stop if the entered seat number does not exist.
        if (found == null) {
            System.out.println("Seat " + input + " does not exist.");
            return;
        }
        // There is nothing to cancel if the seat is already open.
        if (!found.isBooked()) {
            System.out.println("Seat " + input + " is not booked. Nothing changed.");
            return;
        }

        // Ask before changing the booking.
        System.out.print("Confirm cancellation of seat " + input + "? (Y/N): ");
        String confirmation = sc.nextLine().trim();
        // Only Y confirms; any other response leaves the booking unchanged.
        if (!confirmation.equalsIgnoreCase("Y")) {
            System.out.println("Cancellation not confirmed. Seat " + input + " remains booked.");
            return;
        }

        // Cancel the booking through the shared Bookable interface.
        Bookable bookable = found;
        if (bookable.cancel()) {
            System.out.println("Booking for seat " + input + " cancelled. It is Open again.");
            // Show the final active bookings and the updated seat availability.
            printTicketSummary();
            viewSeats();
        } else {
            System.out.println("Seat " + input + " is not booked. Nothing changed.");
        }
    }

    // Print the booked seats and the total amount.
    private static void printTicketSummary() {
        System.out.println();
        System.out.println("========== TICKET SUMMARY ==========");
        System.out.println("Event: " + event.getName());
        System.out.println("Date : " + event.getDate());
        System.out.println("Time : " + event.getTime());
        System.out.println("------------------------------------");
        // Calculate the total from seats that are still booked.
        int count = 0;
        double total = 0;
        for (Seat seat : seats) {
            // Skip open seats because they are not part of the ticket.
            if (!seat.isBooked()) {
                continue;
            }
            // Print this seat, then add its price to the total.
            System.out.printf("%-5s %-9s PHP %,10.2f%n",
                    seat.getSeatNumber(), seat.getSeatType(), seat.getPrice());
            total += seat.getPrice();
            count++;
        }
        // Make it clear when there are no active tickets.
        if (count == 0) {
            System.out.println("No active bookings.");
        }
        System.out.println("------------------------------------");
        System.out.printf("TOTAL               PHP %,10.2f%n", total);
        System.out.println("Seats booked: " + count);
        System.out.println("====================================");
    }

    // Find a seat by number. Return null if it is not in the list.
    private static Seat findSeat(String number) {
        // Compare the input with each seat number, ignoring letter case.
        for (Seat seat : seats) {
            if (seat.getSeatNumber().equalsIgnoreCase(number)) {
                return seat;
            }
        }
        // No matching seat was found.
        return null;
    }

    // Check if the seat was already picked for this booking.
    private static boolean isAlreadyChosen(Seat[] chosen, int count, Seat seat) {
        // Check only the entries that have already been selected.
        for (int i = 0; i < count; i++) {
            if (chosen[i] == seat) {
                return true;
            }
        }
        // The seat is not yet in the user's selection.
        return false;
    }

    // Read a whole number. If the input is not a number, return -1.
    private static int readInt(String prompt) {
        System.out.print(prompt);
        String line = sc.nextLine().trim();
        try {
            // Convert the text input into a menu number.
            return Integer.parseInt(line);
        } catch (NumberFormatException error) {
            // Return an invalid choice when the input is not a whole number.
            return -1;
        }
    }
}
