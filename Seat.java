public abstract class Seat implements Bookable {

    // Each seat stores its details and whether it has been booked.
    private final String seatNumber;
    private final String seatType;
    private final double basePrice;
    private boolean booked;

    // New seats start as not booked.
    public Seat(String seatNumber, String seatType, double basePrice) {
        this.seatNumber = seatNumber;
        this.seatType = seatType;
        this.basePrice = basePrice;
        this.booked = false;
    }

    public abstract double getPrice();

    public String getSeatNumber() {
        return seatNumber;
    }

    public String getSeatType() {
        return seatType;
    }

    // Child classes use this to calculate their prices.
    protected double getBasePrice() {
        return basePrice;
    }

    public boolean isBooked() {
        return booked;
    }

    public String getStatus() {
        if (booked) {
            return "Booked";
        }
        return "Open";
    }

    // Book this seat. Return false if it is already booked.
    @Override
    public boolean book() {
        if (booked) {
            return false;
        }
        booked = true;
        return true;
    }

    // Cancel this booking. Return false if the seat is already open.
    @Override
    public boolean cancel() {
        if (!booked) {
            return false;
        }
        booked = false;
        return true;
    }

    // Print one seat's details in a row.
    public void displayInfo() {
        System.out.printf("%-6s %-9s PHP %9.2f  %s%n",
                seatNumber, seatType, getPrice(), getStatus());
    }
}
