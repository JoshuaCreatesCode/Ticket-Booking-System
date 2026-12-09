package Interfaces;

public interface Bookable {

    // Return true if the booking worked.
    boolean book();

    // Return true if the cancellation worked.
    boolean cancel();
}
