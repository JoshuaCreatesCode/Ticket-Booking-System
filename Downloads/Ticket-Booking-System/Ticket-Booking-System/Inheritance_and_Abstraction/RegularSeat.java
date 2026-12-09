package Inheritance_and_Abstraction;

import Encapsulation.Seat;

public class RegularSeat extends Seat {

    // A regular seat costs its base price.
    public RegularSeat(String seatNumber, double basePrice) {
        super(seatNumber, "Regular", basePrice);
    }

    @Override
    public double getPrice() {
        return getBasePrice();
    }
}
