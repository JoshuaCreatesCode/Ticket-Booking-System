import java.util.Scanner;

public class BookingApp {

    // Reads what the user types in the console.
    private static final Scanner sc = new Scanner(System.in);

    // All movies and their seats. Each movie has its own set of seats.
    private static Event[] events;
    private static Seat[][] allSeats;

    // The movie the user is currently using.
    private static Event event;
    private static Seat[] seats;

    public static void main(String[] args) {
        loadSampleData();

        // The first thing the user sees: the movie list.
        selectMovie();

        // Keep showing the menu until the user chooses 0.
        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println(" TICKET BOOKING ");
            System.out.println("[1] View seats");
            System.out.println("[2] Book seats");
            System.out.println("[3] Cancel  booking ");
            System.out.println("[4] Choose another movie");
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
                case 4:
                    selectMovie();
                    break;
                case 0:
                    System.out.println("Thank you!.");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid menu number. Please choose 0-4.");
            }
        }
    }

    // Create the movies and a separate set of seats for each one.
    private static void loadSampleData() {
        events = new Event[] {
            new Event("Avengers Doomsday: Final Showdown", "December 18, 2026", "3:00 PM"),
            new Event("Spider-Man: Brand New Day", "December 18, 2026", "6:00 PM"),
            new Event("Toy Story 5", "December 19, 2026", "1:00 PM")
        };

        allSeats = new Seat[events.length][];
        for (int i = 0; i < events.length; i++) {
            allSeats[i] = createSeats();
        }
    }

    // Create a fresh set of 12 seats (4 VIP, 8 Regular) for one movie.
    private static Seat[] createSeats() {
        return new Seat[] {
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

    // Show the movies with their date and time, then let the user pick one.
    private static void selectMovie() {
        System.out.println();
        System.out.println(" NOW SHOWING ");
        for (int i = 0; i < events.length; i++) {
            System.out.println("[" + (i + 1) + "] " + events[i].getName());
            System.out.println("    Date: " + events[i].getDate() + "   Time: " + events[i].getTime());
        }

        int choice = 0;
        while (choice < 1 || choice > events.length) {
            choice = readInt("Choose a movie: ");
            if (choice < 1 || choice > events.length) {
                System.out.println("Invalid movie number. Please choose 1-" + events.length + ".");
            }
        }

        // From here on, the rest of the program uses this movie and its seats.
        event = events[choice - 1];
        seats = allSeats[choice - 1];
        System.out.println("You chose: " + event.getName());
    }

    // Show event details and the current status of every seat.
    private static void viewSeats() {
        System.out.println();
        System.out.println("Event: " + event.getName());
        System.out.println("Date : " + event.getDate() + "   Time: " + event.getTime());
        System.out.println("---------------------------------------------");
        System.out.printf("%-6s %-9s %-13s %s%n", "SEAT", "TYPE", "PRICE", "STATUS");
        for (Seat seat : seats) {
            seat.displayInfo();
        }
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
            Bookable bookable = chosen[i];   // book through the interface
            bookable.book();
            total += chosen[i].getPrice();
        }
        printTicketSummary(chosen, count, total);
    }

    // Cancel one booking after the user confirms, then show the updated summary.
    private static void cancelSeat() {
        System.out.print("Enter seat number to cancel: ");
        String input = sc.nextLine().trim().toUpperCase();
        Seat found = findSeat(input);
        if (found == null) {
            System.out.println("Seat " + input + " does not exist.");
            return;
        }
        if (!found.isBooked()) {
            System.out.println("Seat " + input + " is not booked. Nothing changed.");
            return;
        }

        System.out.print("Are you sure you want to cancel seat " + input + "? (Y/N): ");
        String answer = sc.nextLine().trim().toUpperCase();
        if (!answer.equals("Y") && !answer.equals("YES")) {
            System.out.println("Cancellation stopped. Nothing changed.");
            return;
        }

        found.cancel();
        System.out.println("Booking for seat " + input + " cancelled. It is Open again.");
        printBookedSummary();
    }

    // Print a ticket summary of every seat still booked for the current movie.
    private static void printBookedSummary() {
        Seat[] booked = new Seat[seats.length];
        int count = 0;
        double total = 0;
        for (Seat seat : seats) {
            if (seat.isBooked()) {
                booked[count++] = seat;
                total += seat.getPrice();
            }
        }

        if (count == 0) {
            System.out.println("No booked seats left for this movie.");
            return;
        }
        System.out.println();
        System.out.println("Updated ticket after cancellation:");
        printTicketSummary(booked, count, total);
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

    // Find a seat in the current movie by its seat number.
    private static Seat findSeat(String number) {
        for (Seat seat : seats) {
            if (seat.getSeatNumber().equalsIgnoreCase(number)) {
                return seat;
            }
        }
        return null;
    }

    // Check if a seat is already in the current booking.
    private static boolean isAlreadyChosen(Seat[] chosen, int count, Seat seat) {
        for (int i = 0; i < count; i++) {
            if (chosen[i] == seat) {
                return true;
            }
        }
        return false;
    }

    // Read a whole number safely. Letters return -1 instead of crashing.
    private static int readInt(String prompt) {
        System.out.print(prompt);
        String line = sc.nextLine().trim();
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
