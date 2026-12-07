package Polymorphism;

import Encapsulation.Seat;

/** Displays any kind of seat through the shared Seat parent type. */
public final class SeatDisplay {

    private SeatDisplay() {
        // Utility class; do not create instances.
    }

    public static void displaySeats(Seat[] seats) {
        for (Seat seat : seats) {
            // getPrice() is overridden by RegularSeat and VipSeat.
            System.out.printf("%-6s %-9s PHP %9.2f  %s%n",
                    seat.getSeatNumber(), seat.getSeatType(), seat.getPrice(), seat.getStatus());
        }
    }
}
