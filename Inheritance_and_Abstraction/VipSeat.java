package Inheritance_and_Abstraction;

import Encapsulation.Seat;

public class VipSeat extends Seat {

    // VIP seats cost extra on top of the base price.
    private static final double VIP_SURCHARGE = 150.00;

    public VipSeat(String seatNumber, double basePrice) {
        super(seatNumber, "VIP", basePrice);
    }

    @Override
    public double getPrice() {
        return getBasePrice() + VIP_SURCHARGE;
    }
}
