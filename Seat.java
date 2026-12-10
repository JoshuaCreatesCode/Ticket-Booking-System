public abstract class Seat implements Bookable {

    private final String seatNumber;
    private final String seatType;
    private final double basePrice;
    private boolean booked;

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

    @Override
    public boolean book() {
        if (booked) {
            return false;
        }
        booked = true;
        return true;
    }

    @Override
    public boolean cancel() {
        if (!booked) {
            return false;
        }
        booked = false;
        return true;
    }

    public void displayInfo() {
        System.out.printf("%-6s %-9s PHP %9.2f  %s%n",
                seatNumber, seatType, getPrice(), getStatus());
    }
}
