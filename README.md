# Ticket Booking - FINAL PROJECT IN IT-OOPROG21 

*JOSHUA BONTUYAN*
*EARL ADRIAN MANABA*

This example shows a user booking seats A1 and B1, then confirming cancellation of B1. The final summary keeps A1 and removes B1.

 TICKET BOOKING
[1] View seats
[2] Book seats
[3] Cancel  booking
[0] Exit
Choose: 2

Event: Avengers Doomsday: Final Showdown
Date : December 18, 2026   Time: 3:00 PM
---------------------------------------------
SEAT   TYPE      PRICE         STATUS
A1     VIP       PHP    500.00  Open
A2     VIP       PHP    500.00  Open
A3     VIP       PHP    500.00  Open
A4     VIP       PHP    500.00  Open
B1     Regular   PHP    250.00  Open
B2     Regular   PHP    250.00  Open
B3     Regular   PHP    250.00  Open
B4     Regular   PHP    250.00  Open
C1     Regular   PHP    250.00  Open
C2     Regular   PHP    250.00  Open
C3     Regular   PHP    250.00  Open
C4     Regular   PHP    250.00  Open
---------------------------------------------
Enter a seat number (e.g. A1) one at a time. Enter 0 to finish.
Seat number: A1
Seat A1 added.
Seat number: B1
Seat B1 added.
Seat number: 0

========== TICKET SUMMARY ==========
Event: Avengers Doomsday: Final Showdown
Date : December 18, 2026
Time : 3:00 PM
------------------------------------
A1    VIP       PHP     500.00
B1    Regular   PHP     250.00
------------------------------------
TOTAL               PHP     750.00
Seats booked: 2
====================================

 TICKET BOOKING
[1] View seats
[2] Book seats
[3] Cancel  booking
[0] Exit
Choose: 3
Enter seat number to cancel: B1
Confirm cancellation of seat B1? (Y/N): Y
Booking for seat B1 cancelled. It is Open again.

========== TICKET SUMMARY ==========
Event: Avengers Doomsday: Final Showdown
Date : December 18, 2026
Time : 3:00 PM
------------------------------------
A1    VIP       PHP     500.00
------------------------------------
TOTAL               PHP     500.00
Seats booked: 1
====================================

Event: Avengers Doomsday: Final Showdown
Date : December 18, 2026   Time: 3:00 PM
---------------------------------------------
SEAT   TYPE      PRICE         STATUS
A1     VIP       PHP    500.00  Booked
A2     VIP       PHP    500.00  Open
A3     VIP       PHP    500.00  Open
A4     VIP       PHP    500.00  Open
B1     Regular   PHP    250.00  Open
B2     Regular   PHP    250.00  Open
B3     Regular   PHP    250.00  Open
B4     Regular   PHP    250.00  Open
C1     Regular   PHP    250.00  Open
C2     Regular   PHP    250.00  Open
C3     Regular   PHP    250.00  Open
C4     Regular   PHP    250.00  Open
---------------------------------------------

 TICKET BOOKING
[1] View seats
[2] Book seats
[3] Cancel  booking
[0] Exit
Choose: 0
Thank you!.


Entering `N` at the cancellation confirmation prompt leaves the seat booked and does not print a changed summary.
