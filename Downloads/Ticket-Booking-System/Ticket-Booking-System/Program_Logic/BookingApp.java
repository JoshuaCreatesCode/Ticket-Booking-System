package Program_Logic;

import java.util.Scanner;
import Classes_and_Constructors.Event;
import Encapsulation.Seat;
import Interfaces.Bookable;
import Inheritance_and_Abstraction.RegularSeat;
import Inheritance_and_Abstraction.VipSeat;
import Polymorphism.SeatDisplay;

public class BookingApp {

    // Reads what the user types in the console.
    private static final Scanner sc = new Scanner(System.in);
    private static Event event;
    private static Seat[] seats;

    public static void main(String[] args) {
        loadSampleData();

        // Keep showing the menu until the user chooses 0.
        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println(" TICKET BOOKING ");
            System.out.println("[1] View seats");
            System.out.println("[2] Book seats");
            System.out.println("[3] Cancel  booking ");
            System.out.println("[0] Exit");

            int choice = readInt("Choose: ");
            switch (choice) {
                case 1:
                    viewSeats();
                    break;
                case 2:
                    bookSeats();
                    break;
                case 3:
                    cancelSeat();
                    break;
                case 0:
                    System.out.println("Thank you!.");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid menu number. Please choose 0-3.");
            }
        }
    }

    // Create the event and all seats used by this program.
    private static void loadSampleData() {
        event = new Event("Avengers Doomsday: Final Showdown", "December 18, 2026", "3:00 PM");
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
        SeatDisplay.displaySeats(seats);
        System.out.println("---------------------------------------------");
    }

    // Let the user choose seats, then book them and show the total cost.
    private static void bookSeats() {
        viewSeats();
        Seat[] chosen = new Seat[seats.length];
        int count = 0;

        System.out.println("Enter a seat number (e.g. A1) one at a time. Enter 0 to finish.");
        while (true) {
            System.out.print("Seat number: ");
            String input = sc.nextLine().trim().toUpperCase();

            if (input.equals("0")) {
                break;
            }
            Seat found = findSeat(input);
            if (found == null) {
                System.out.println("Seat " + input + " does not exist.");
            } else if (found.isBooked()) {
                System.out.println("Seat " + input + " is already booked.");
            } else if (isAlreadyChosen(chosen, count, found)) {
                System.out.println("Seat " + input + " is already in this booking.");
            } else {
                chosen[count++] = found;
                System.out.println("Seat " + input + " added.");
            }
        }

        if (count == 0) {
            System.out.println("No seats selected. Nothing was booked.");
            return;
        }

        double total = 0;
        for (int i = 0; i < count; i++) {
            Bookable bookable = chosen[i];
            bookable.book();
            total += chosen[i].getPrice();
        }
        printTicketSummary(chosen, count, total);
    }

    // Cancel one booking if that seat is currently booked.
    private static void cancelSeat() {
        System.out.print("Enter seat number to cancel: ");
        String input = sc.nextLine().trim().toUpperCase();
        Seat found = findSeat(input);
        if (found == null) {
            System.out.println("Seat " + input + " does not exist.");
            return;
        }
        Bookable bookable = found;
        if (bookable.cancel()) {
            System.out.println("Booking for seat " + input + " cancelled. It is Open again.");
        } else {
            System.out.println("Seat " + input + " is not booked. Nothing changed.");
        }
    }

    // Print the booked seats and the total amount.
    private static void printTicketSummary(Seat[] chosen, int count, double total) {
        System.out.println();
        System.out.println("========== TICKET SUMMARY ==========");
        System.out.println("Event: " + event.getName());
        System.out.println("Date : " + event.getDate());
        System.out.println("Time : " + event.getTime());
        System.out.println("------------------------------------");
        for (int i = 0; i < count; i++) {
            System.out.printf("%-5s %-9s PHP %,10.2f%n",
                    chosen[i].getSeatNumber(), chosen[i].getSeatType(), chosen[i].getPrice());
        }
        System.out.println("------------------------------------");
        System.out.printf("TOTAL               PHP %,10.2f%n", total);
        System.out.println("Seats booked: " + count);
        System.out.println("====================================");
    }

    // Find a seat by number. Return null if it is not in the list.
    private static Seat findSeat(String number) {
        for (Seat seat : seats) {
            if (seat.getSeatNumber().equalsIgnoreCase(number)) {
                return seat;
            }
        }
        return null;
    }

    // Check if the seat was already picked for this booking.
    private static boolean isAlreadyChosen(Seat[] chosen, int count, Seat seat) {
        for (int i = 0; i < count; i++) {
            if (chosen[i] == seat) {
                return true;
            }
        }
        return false;
    }

    // Read a whole number. If the input is not a number, return -1.
    private static int readInt(String prompt) {
        System.out.print(prompt);
        String line = sc.nextLine().trim();
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException error) {
            return -1;
        }
    }
}
