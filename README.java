# Ticket Booking System

**IT-OOPROG21 Final Project** · Java console application

**Members:** Joshua Bontuyan, Earl Adrian Manaba
**Section:** BSIT 2A

## Description

A console program where the user picks a movie, views its seats, books one or more seats, and gets a ticket summary with the total price. Data is kept in memory (arrays), with no database or file saving.

## Features

- 3 movies, each with its own date and time, shown first when the program starts
- 12 seats per movie (4 VIP, 8 Regular), with separate bookings per movie
- Menu: View seats, Book seats, Cancel booking, Choose another movie, Exit
- Book several seats in one booking (enter 0 to finish)
- Ticket summary with event, date, time, each seat's price and the total
- Error messages that change nothing: unknown seat, already-booked seat, same seat twice, no seats chosen, wrong menu or movie number
- Letters typed instead of numbers do not crash the program

## How to run

Put all the `.java` files in one folder, then:

```
javac *.java
java BookingApp
```

If the files are organized in packages, run from the project root:

```
javac */*.java
java Program_Logic.BookingApp
```

## Files

| File | Role |
|---|---|
| `Bookable.java` | Interface with `book()` and `cancel()` |
| `Seat.java` | Abstract parent class (private fields, abstract `getPrice()`) |
| `RegularSeat.java` | Child class: price = base price |
| `VipSeat.java` | Child class: price = base price + 150 |
| `Event.java` | Holds a movie's name, date and time |
| `BookingApp.java` | Main class: movie selection, menu, booking, summary |

## Class diagram

```
        <<interface>>
         Bookable
       + book()  + cancel()
             ^
             | implements
     <<abstract>> Seat
  - seatNumber, seatType, basePrice, booked
  + abstract getPrice()
  + book(), cancel(), displayInfo()
        ^                 ^
        |                 |
   RegularSeat         VipSeat
   getPrice()          getPrice() = base + 150

   Event (name, date, time)       BookingApp (main, menu, workflow)
```

## OOP concepts

| Concept | Where |
|---|---|
| Classes and constructors | `new VipSeat("A1", 350.00)`, `new Event(...)` |
| Encapsulation | Private fields in `Seat`; status changed only by `book()` and `cancel()` |
| Inheritance and abstraction | `Seat` -> `RegularSeat`, `VipSeat`; abstract `getPrice()` |
| Polymorphism | `for (Seat seat : seats) seat.displayInfo();` |
| Interface | `Bookable bookable = chosen[i]; bookable.book();` |
| Program logic | Arrays, menu loop, `switch`, input checks, `try/catch` |

## Sample output

### 1. Start: choose a movie, then view seats

```
 NOW SHOWING 
[1] Avengers Doomsday: Final Showdown
    Date: December 18, 2026   Time: 3:00 PM
[2] Spider-Man: Brand New Day
    Date: December 18, 2026   Time: 6:00 PM
[3] Toy Story 5
    Date: December 19, 2026   Time: 1:00 PM
Choose a movie: 1
You chose: Avengers Doomsday: Final Showdown

 TICKET BOOKING 
[1] View seats
[2] Book seats
[3] Cancel  booking 
[4] Choose another movie
[0] Exit
Choose: 1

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
```

### 2. Book seats, with errors, and the ticket summary

```
Choose: 2
Enter a seat number (e.g. A1) one at a time. Enter 0 to finish.
Seat number: A1
Seat A1 added.
Seat number: B2
Seat B2 added.
Seat number: A1
Seat A1 is already in this booking.
Seat number: Z9
Seat Z9 does not exist.
Seat number: 0

========== TICKET SUMMARY ==========
Event: Avengers Doomsday: Final Showdown
Date : December 18, 2026
Time : 3:00 PM
------------------------------------
A1    VIP       PHP     500.00
B2    Regular   PHP     250.00
------------------------------------
TOTAL               PHP     750.00
Seats booked: 2
====================================
```

### 3. Booked seats show as Booked

```
Choose: 1

Event: Avengers Doomsday: Final Showdown
Date : December 18, 2026   Time: 3:00 PM
---------------------------------------------
SEAT   TYPE      PRICE         STATUS
A1     VIP       PHP    500.00  Booked
A2     VIP       PHP    500.00  Open
A3     VIP       PHP    500.00  Open
A4     VIP       PHP    500.00  Open
B1     Regular   PHP    250.00  Open
B2     Regular   PHP    250.00  Booked
B3     Regular   PHP    250.00  Open
B4     Regular   PHP    250.00  Open
C1     Regular   PHP    250.00  Open
C2     Regular   PHP    250.00  Open
C3     Regular   PHP    250.00  Open
C4     Regular   PHP    250.00  Open
---------------------------------------------
```

### 4. Wrong menu number

```
Choose: 9
Invalid menu number. Please choose 0-4.
```

### 5. Choose another movie (it has its own seats)

```
Choose: 4

 NOW SHOWING 
[1] Avengers Doomsday: Final Showdown
    Date: December 18, 2026   Time: 3:00 PM
[2] Spider-Man: Brand New Day
    Date: December 18, 2026   Time: 6:00 PM
[3] Toy Story 5
    Date: December 19, 2026   Time: 1:00 PM
Choose a movie: 2
You chose: Spider-Man: Brand New Day
```

Seat A1 is still Open here, because each movie has its own seats.

```
Choose: 2
Enter a seat number (e.g. A1) one at a time. Enter 0 to finish.
Seat number: C1
Seat C1 added.
Seat number: 0

========== TICKET SUMMARY ==========
Event: Spider-Man: Brand New Day
Date : December 18, 2026
Time : 6:00 PM
------------------------------------
C1    Regular   PHP     250.00
------------------------------------
TOTAL               PHP     250.00
Seats booked: 1
====================================
```

### 6. Cancel a seat that is not booked, then exit

```
Choose: 3
Enter seat number to cancel: A1
Seat A1 is not booked. Nothing changed.

Choose: 0
Thank you!.
```

## Contributions

- **Joshua Bontuyan:**
- **Earl Adrian Manaba:**
