import java.io.*;
// import java.util.*;

// ================= VALIDATOR CLASS =================
class Validator {

    public static boolean isNotEmpty(String str) {
        return str != null && !str.trim().isEmpty();
    }

    public static boolean isValidAge(int age) {
        return age >= 1 && age <= 100;
    }

    public static boolean isPositive(double val) {
        return val > 0;
    }

    public static boolean isValidStatus(String status) {

        return status != null &&
               (status.equals("Scheduled") ||
                status.equals("Delayed") ||
                status.equals("Cancelled") ||
                status.equals("Departed"));
    }
}

// ================= PERSON CLASS =================
abstract class Person {

    private String name;
    private String id;
    private String phone;
    private int age;

    // ================= DEFAULT CONSTRUCTOR =================
    Person() {
        name = "N/A";
        id = "N/A";
        phone = "N/A";
        age = 0;
    }

    // ================= PARAMETERIZED CONSTRUCTOR =================
    Person(String n, String i, int a, String p) {
        name = n;
        id = i;
        age = a;
        phone = p;
    }

    // ================= ABSTRACT METHOD =================
    public abstract String getdetails();

    // ================= GETTERS =================
    public String getName() {
        return name;
    }

    public String getPersonID() {
        return id;
    }

    public int getAge() {
        return age;
    }

    public String getPhone() {
        return phone;
    }

    // ================= SETTERS =================
    public void setName(String n) {
        if (Validator.isNotEmpty(n)) {
            name = n;
        }
    }

    public void setAge(int a) {
        if (Validator.isValidAge(a)) {
            age = a;
        }
    }

    public void setPhone(String p) {
        if (Validator.isNotEmpty(p)) {
            phone = p;
        }
    }
}
// ================= PASSENGER CLASS =================
class Passenger extends Person {

    private String passport;
    private String nationality;

    // ================= DEFAULT CONSTRUCTOR =================
    Passenger() {
        super();
        passport = "N/A";
        nationality = "N/A";
    }

    // ================= PARAMETERIZED CONSTRUCTOR =================
    Passenger(String n, String i, int a, String p, String pa, String na) {
        super(n, i, a, p);
        passport = pa;
        nationality = na;
    }

    // ================= GETTERS =================
    public String getPassport() {
        return passport;
    }

    public String getNationality() {
        return nationality;
    }

    // ================= SETTERS =================
    public void setPassport(String p) {
        if (Validator.isNotEmpty(p)) {
            passport = p;
        }
    }

    public void setNationality(String n) {
        if (Validator.isNotEmpty(n)) {
            nationality = n;
        }
    }

    // ================= OVERRIDE =================
    @Override
    public String getdetails() {                            // this function was defined in Person class
        return "Passenger ID: " + getPersonID() +           // as abstract so its overriden here, 
               "\nName: " + getName() +                     // we can use the getters of Person class to 
               "\nAge: " + getAge() +                       // get the common details and add the specific details of Passenger class here
               "\nPhone: " + getPhone() +                   // used for giveing detail fir GUI
               "\nPassport: " + passport +
               "\nNationality: " + nationality;
    }

    // ================= FILE SAVE =================
    public String addtoFile() {
        return getName() + "|" +
               getPersonID() + "|" +
               getAge() + "|" +
               getPhone() + "|" +
               passport + "|" +
               nationality;
    }
}
// ================= FLIGHT CLASS =================
class Flight {

    private String flightNo;
    private String origin;
    private String destination;
    private String departure;
    private String arrival;
    private String status;

    private double price;

    private String[] seats = new String[100];
    private int booked;

    // ================= DEFAULT CONSTRUCTOR =================
    Flight() {

        flightNo = "N/A";
        origin = "N/A";
        destination = "N/A";
        departure = "N/A";
        arrival = "N/A";

        status = "Scheduled";
        price = 0;
        booked = 0;

        for (int i = 0; i < 100; i++) {
            seats[i] = "";
        }
    }

    // ================= PARAMETERIZED CONSTRUCTOR =================
    Flight(String fNo,
           String org,
           String des,
           String depar,
           String arr,
           double p,
           String s) {

        flightNo = fNo;
        origin = org;
        destination = des;
        departure = depar;
        arrival = arr;
        price = p;
        status = s;
        booked = 0;

        for (int i = 0; i < 100; i++) {
            seats[i] = "";
        }
    }

    // ================= GETTERS =================
    public String getFlightNo() { return flightNo; }
    public String getOrigin() { return origin; }
    public String getDestination() { return destination; }
    public String getStatus() { return status; }
    public double getPrice() { return price; }
    public int getBookedSeats() { return booked; }
    public int getAvailableSeats() { return 100 - booked; }

    // ================= SEAT VALIDATION =================
    public boolean isValidSeat(String seat) {

        if (seat.length() < 2) return false;                                 // This function checks the input seat string if its valid
        if (seat.charAt(0) != 'A') return false;                      // first it checks if string has atleast 2 character and 
                                                                            
        try {
            int seatNum = Integer.parseInt(seat.substring(1));   // then checks if char starts with 'A' then it tries to parse the 
            return seatNum >= 1 && seatNum <= 100;                           // number part and checks if its between 1 and 100
        }
        catch (Exception e) {
            return false;   // invalid number format
        }
    }

    // ================= BOOK SEAT =================
    public boolean bookSeat(String seat, String passengerID) {

        if (!isValidSeat(seat)) return false;                       // first it checks if the seat string is valid using the above function if not valid returns false

        try {
            int index = Integer.parseInt(seat.substring(1)) - 1;  // Extract seat number from seat string Convert it to integer and subtract 1 because array index starts from 0

            if (!seats[index].equals("")) return false;       // Check if seat is already booked (not empty), if yes return false

            seats[index] = passengerID;                               // stores passenger id in the seat index to mark it as booked and also to know which passenger booked that seat
            booked++;                                                // increase booked count

            return true; // booking successful
        }
        catch (Exception e) {
            return false;                                      // safety fallback to prevent program crash in case of unexpected errors
        }
    }

    // ================= CANCEL SEAT =================
    public boolean cancelSeat(String seat) {

        if (!isValidSeat(seat)) return false;       // first it checks if the seat string is valid using the above function if not valid returns false

        try {
            int index = Integer.parseInt(seat.substring(1)) - 1;  // Extract seat number from seat string Convert it to integer and subtract 1 because array index starts from 0

            if (seats[index].equals("")) return false;    // Check if seat is empty , if yes return false

            seats[index] = "";                 // Mark the seat as available by setting it to empty string and also removing the passenger id stored there
            booked--;                          // decrease booked count

            return true; // cancellation successful
        }
        catch (Exception e) {
            return false;                     // safety fallback to prevent program crash in case of unexpected errors
        }
    }

    // ================= CHECK SEAT =================
    public boolean isSeatBooked(String seat) {                // this function has similar logic to bookseat and cancel seat but it just checks the availabilty
        if (!isValidSeat(seat)) return false;                 // of seat which is to be used in validation of input in GUI or any other part of code if necessary in future

        try {
            int index = Integer.parseInt(seat.substring(1)) - 1;
            return !seats[index].equals("");
        }
        catch (Exception e) {
            return false;
        }
    }

    // ================= GET PASSENGER ON SEAT =================
    public String getPassengerOnSeat(String seat) {     // this function is used to get passenger id on a booked seat
        if (!isValidSeat(seat)) return "";              // this functiion is not used in the code but can be used in future 
        try {
            int index = Integer.parseInt(seat.substring(1)) - 1;
            return seats[index];
        }
        catch (Exception e) {
            return "";
        }
    }

    // ================= DETAILS =================
    public String getdetails() {
        return "Flight No: " + flightNo +
               "\nOrigin: " + origin +
               "\nDestination: " + destination +
               "\nDeparture: " + departure +
               "\nArrival: " + arrival +
               "\nStatus: " + status +
               "\nPrice: " + price +
               "\nAvailable Seats: " + getAvailableSeats();
    }

    // ================= FILE SAVE =================
    public String addtoFile() {
        return flightNo + "|" +
               origin + "|" +
               destination + "|" +
               departure + "|" +
               arrival + "|" +
               price + "|" +
               status;
    }
}
// ================= BOOKING CLASS =================
class Booking {

    private String bookingId;
    private String passengerId;
    private String flightNo;
    private String seatNumber;
    private String bookingDate;
    private String status;

    private double amountPaid;

    // ================= DEFAULT CONSTRUCTOR =================
    Booking() {

        bookingId = "N/A";
        passengerId = "N/A";
        flightNo = "N/A";
        seatNumber = "N/A";
        bookingDate = "N/A";

        status = "Confirmed";
        amountPaid = 0;
    }

    // ================= PARAMETERIZED CONSTRUCTOR =================
    Booking(String bookingId,
            String passengerId,
            String flightNo,
            String seat,
            String date,
            String status,
            double amount) {

        this.bookingId = bookingId;
        this.passengerId = passengerId;
        this.flightNo = flightNo;
        this.seatNumber = seat;
        this.bookingDate = date;
        this.status = status;
        this.amountPaid = amount;
    }

    // ================= GETTERS =================
    public String getBookingId() { return bookingId; }
    public String getPassengerId() { return passengerId; }
    public String getFlightNo() { return flightNo; }
    public String getSeatNumber() { return seatNumber; }
    public String getBookingDate() { return bookingDate; }
    public String getStatus() { return status; }
    public double getAmountPaid() { return amountPaid; }

    // ================= CANCEL BOOKING =================
    public boolean cancelBooking() {                             // it only sets the status of booking to cancelled just to keep the record of cancelled booking but 

        if (status.equals("Cancelled")) return false;  // the actual cancellation of seat and refunding is handled in AirlineSystem class when cancelTicket function is called

        status = "Cancelled";
        return true;
    }

    // ================= DETAILS =================
    public String getdetails() {

        return "Booking ID: " + bookingId +
               "\nPassenger ID: " + passengerId +
               "\nFlight No: " + flightNo +
               "\nSeat Number: " + seatNumber +
               "\nBooking Date: " + bookingDate +
               "\nStatus: " + status +
               "\nAmount Paid: " + amountPaid;
    }

    // ================= FILE SAVE =================
    public String addtoFile() {

        return bookingId + "|" +
               passengerId + "|" +
               flightNo + "|" +
               seatNumber + "|" +
               bookingDate + "|" +
               status + "|" +
               amountPaid;
    }
}
// ================= AIRLINE SYSTEM CLASS =================
class AirlineSystem {

    private static final int MAX = 100;

    private Flight[] flights = new Flight[MAX];
    private Passenger[] passengers = new Passenger[MAX];
    private Booking[] bookings = new Booking[MAX];

    private int flightcount;
    private int passengercount;
    private int bookingcount;

    // ================= CONSTRUCTOR =================
    AirlineSystem() {
        flightcount = passengercount = bookingcount = 0;
        loadAll();
    }

    // ================= LOAD ALL =================
    public void loadAll() {
        loadFlights();
        loadPassengers();
        loadBookings();
    }

    // ================= LOAD FLIGHTS =================
    public void loadFlights() {
       // buffered reader is used to read the flights.txt file line by line, its written in try so file is closed automatically after reading and error handling
        try (BufferedReader reader = new BufferedReader(new FileReader("flights.txt"))) {

            String line;

            while ((line = reader.readLine()) != null && flightcount < MAX) { // while loop reads line by line until end of file or until we reach the maximum limit of flights

                if (line.trim().isEmpty()) continue;  // this checks if line has only spaces and if its empty it skips to next line

                String[] d = line.split("\\|"); // this splits the line in parts by | and stores it in array in proper order to the flight constructor
                if (d.length < 7) continue;            // this checks if the line has all 7 required parts if not it skips to next line

                try {
                    flights[flightcount++] = new Flight(         // creates a flight object from the data in file and adds it to the flights array and increases the flight count
                        d[0], d[1], d[2], d[3],
                        d[4], Double.parseDouble(d[5]), d[6]
                    );
                }
                catch (Exception e) { // catch exception and skip it
                    continue; // skip corrupted record
                }
            }

        }
        catch (IOException e) { // catch exception if file not found or error in reading file
            System.out.println("Error loading flights file.");
        }
    }

    // ================= LOAD PASSENGERS =================
    public void loadPassengers() {  // same things used as in loadFlights but with passengers.txt and passenger constructor

        try (BufferedReader reader = new BufferedReader(new FileReader("passengers.txt"))) {

            String line;

            while ((line = reader.readLine()) != null && passengercount < MAX) {

                if (line.trim().isEmpty()) continue;

                String[] d = line.split("\\|");
                if (d.length < 6) continue;

                try {
                    passengers[passengercount++] = new Passenger(
                        d[0], d[1], Integer.parseInt(d[2]),
                        d[3], d[4], d[5]
                    );
                }
                catch (Exception e) {
                    continue;
                }
            }

        }
        catch (IOException e) {
            System.out.println("Error loading passengers file.");
        }
    }

    // ================= LOAD BOOKINGS =================
    public void loadBookings() {  // mostly same as loadflight function 

        try (BufferedReader reader = new BufferedReader(new FileReader("bookings.txt"))) {

            String line;

            while ((line = reader.readLine()) != null && bookingcount < MAX) {

                if (line.trim().isEmpty()) continue;

                String[] d = line.split("\\|");
                if (d.length < 7) continue;

            try {
                bookings[bookingcount] = new Booking(
                    d[0], d[1], d[2], d[3],
                    d[4], d[5], Double.parseDouble(d[6])
                );

                Flight f = findFlight(d[2]);  // this line finds flight using flight number from booking.txt
                if (f != null) {              // this line checks if flight exist 
                    f.bookSeat(d[3], d[1]);   // this line books seat on that flight no using seat no and passenger id 
                }

                bookingcount++;             // increases booking count after successfully loading booking and booking seat on flight
            }
                
                catch (Exception e) {     // if there is a bad line in booking.txt it will skip that line and continue loading next lines without crashing the program
                    continue;
                }
            }

        }
        catch (IOException e) { // catch exception if file not found or error in reading file
            System.out.println("Error loading bookings file.");
        }
    }

    // ================= SAVE FLIGHTS =================
    public void saveFlights() {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("flights.txt"))) {

            for (int i = 0; i < flightcount; i++) {      // reads through all the records in array using addtofile function  of flight class
                writer.write(flights[i].addtoFile());
                writer.newLine();                       // new line after each record to save it in proper format in file
            }

        }
        catch (IOException e) {
            System.out.println("Error saving flights.");
        }
    }

    // ================= SAVE PASSENGERS =================
    public void savePassengers() {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("passengers.txt"))) {

            for (int i = 0; i < passengercount; i++) {
                writer.write(passengers[i].addtoFile());
                writer.newLine();
            }

        }
        catch (IOException e) {
            System.out.println("Error saving passengers.");
        }
    }

    // ================= SAVE BOOKINGS =================
    public void saveBookings() {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("bookings.txt"))) {

            for (int i = 0; i < bookingcount; i++) {
                writer.write(bookings[i].addtoFile());
                writer.newLine();
            }

        }
        catch (IOException e) {
            System.out.println("Error saving bookings.");
        }
    }

    // ================= FIND PASSENGER =================
    public Passenger findPassenger(String passengerID) {

        for (int i = 0; i < passengercount; i++) {     // searchs through passenger array and finds pasenger id using getter of person class
            if (passengers[i].getPersonID().equals(passengerID))
                return passengers[i];              // if id is found it gives the object cintaining that passenger id and all details of that passenger
        }
        return null;  // if passenger id is not found it returns null to indicate that passenger was not found
    }

    // ================= FIND FLIGHT =================
    public Flight findFlight(String flightNo) { // same as passenger search but with flight number and flight array

        for (int i = 0; i < flightcount; i++) {
            if (flights[i].getFlightNo().equals(flightNo))
                return flights[i];
        }
        return null;
    }

    // ================= FIND BOOKING =================
    public Booking findBooking(String bookingID) { // same as passenger search but with booking id and booking array

        for (int i = 0; i < bookingcount; i++) {
            if (bookings[i].getBookingId().equals(bookingID))
                return bookings[i];
        }
        return null;
    }

    // ================= GENERATE BOOKING ID =================
    public String generateBookingId() {

        int num = bookingcount + 1;       // takes booking count and adds 1 to it to generate new booking id in format B001, B002, ..., B100

        if (num < 10) return "B00" + num;  // if digit is less than 10 it adds two zeros before it to maintain the format
        else if (num < 100) return "B0" + num; // if digit is less than 100 but greater than or equal to 10 it adds one zero before it to maintain the format
        else return "B" + num;     // if digit is 100 or more it just adds B before it to maintain the format
    }

    // ================= ADD FLIGHT =================
    public boolean addFlight(Flight f) {

        if (flightcount >= MAX || findFlight(f.getFlightNo()) != null) // this checks if array has reached maximum limit of there is a flight with same flight no tha already exists ths flight object
            return false;

        flights[flightcount++] = f;  // add the flight object to the array at current index and increase the flight count
        saveFlights();
        return true;
    }

    // ================= ADD PASSENGER =================
    public boolean addPassenger(Passenger p) { // same as flight addition but with passenger object and passenger array

        if (passengercount >= MAX || findPassenger(p.getPersonID()) != null)
            return false;

        passengers[passengercount++] = p;
        savePassengers();
        return true;
    }

    // ================= BOOK TICKET =================
    public String bookTicket(String passengerID, String flightNo, String seat) {

        Passenger p = findPassenger(passengerID);          // creation of passenger object and using find passenger function to find object with same passenger id as input
        if (p == null) {                                  // if there is no object with this passenger id
            System.out.println("Passenger not found!");
            return "";
        }

        Flight f = findFlight(flightNo);                   // creation of flight object and using find flight function to find object with same flight no as input
        if (f == null) {                                  // if there is no object with this flight number
            System.out.println("Flight not found!");
            return "";
        }

        if (!f.bookSeat(seat, passengerID)) {            // trys to book a seat with this seat and passsenger id and prints this if booking failed
            System.out.println("Seat unavailable!");
            return "";
        }

        String id = generateBookingId();

        bookings[bookingcount++] = new Booking(    // put the booking in current index and increase the count and add these values to this booking object via constructor
            id, passengerID, flightNo,
            seat, "Today", "Confirmed", f.getPrice()
        );

        saveBookings();
        saveFlights();

        System.out.println("Booking Successful!");
        return id;
    }

    // ================= CANCEL TICKET =================
    public boolean cancelTicket(String bookingID) {

        for (int i = 0; i < bookingcount; i++) {

            if (bookings[i].getBookingId().equals(bookingID)) { // checks the whole booking array to find same booking id

                Flight f = findFlight(bookings[i].getFlightNo()); // find the flight no related to this booking 
                if (f != null) {                                  // make sure that flight exists
                    f.cancelSeat(bookings[i].getSeatNumber());    // cancel that seat and make that seat available again on that flight
                }

                bookings[i].cancelBooking();                     // change the status of booking to cancelled for records

                saveFlights();
                saveBookings();

                System.out.println("Booking Cancelled Successfully!");
                return true;
            }
        }

        System.out.println("Booking ID not found!");
        return false;
    }

    // ================= DETAILS FUNCTIONS =================
    public void FlightDetails(String flightNo) {
        Flight f = findFlight(flightNo); // find flight object with this flight no makes sure it exists and give its detail using get detail function
        if (f != null) {
            System.out.println("\n===== FLIGHT DETAILS =====");
            System.out.println(f.getdetails());
        } else {
            System.out.println("Flight not found!");
        }
    }

    public void PassengerDetails(String passengerID) {
        Passenger p = findPassenger(passengerID); // find passenger object with this passenger id makes sure it exists and give its detail using get detail function
        if (p != null) {
            System.out.println("\n===== PASSENGER DETAILS =====");
            System.out.println(p.getdetails());
        } else {
            System.out.println("Passenger not found!");
        }
    }

    public void BookingDetails(String bookingID) {
        Booking b = findBooking(bookingID); // find booking object with this booking id makes sure it exists and give its detail using get detail function
        if (b != null) {
            System.out.println("\n===== BOOKING DETAILS =====");
            System.out.println(b.getdetails());
        } else {
            System.out.println("Booking not found!");
        }
    }
}

//===================== MAIN CLASS =======================
public class Main {

    public static void main(String[] args) {

        AirlineSystem sys = new AirlineSystem();

        new MainMenuGUI(sys);
    }
}










// ===================== CONSOLE MAIN CLASS =======================
// public class Main {

//     public static void main(String[] args) {

//         AirlineSystem sys = new AirlineSystem();
//         Scanner input = new Scanner(System.in);

//         int choice;

//         while (true) {

//             System.out.println("\n==============================");
//             System.out.println(" AIRLINE MANAGEMENT SYSTEM");
//             System.out.println("==============================");

//             System.out.println("1. Add Flight");
//             System.out.println("2. Add Passenger");
//             System.out.println("3. Book Ticket");
//             System.out.println("4. Cancel Ticket");
//             System.out.println("5. Search Flight");
//             System.out.println("6. Search Passenger");
//             System.out.println("7. Search Booking");
//             System.out.println("8. Exit");

//             while (true) {

//                 System.out.print("Enter Choice: ");

//                 try {
//                     choice = input.nextInt();

//                     if (choice >= 1 && choice <= 8) {
//                         break;
//                     }

//                     System.out.println("Invalid choice!");

//                 }
//                 catch (Exception e) {
//                     System.out.println("Please enter a number (1-8)!");
//                     input.next(); // clears wrong input
//                 }
//             }

//             // ================= ADD FLIGHT =================
//             if (choice == 1) {

//                 System.out.print("Flight No: ");
//                 String no = input.next();

//                 while (sys.findFlight(no) != null) {
//                     System.out.print("Flight exists! Enter again: ");
//                     no = input.next();
//                 }

//                 System.out.print("Origin: ");
//                 String origin = input.next();

//                 while (!Validator.isNotEmpty(origin)) {
//                     System.out.print("Invalid origin! Enter again: ");
//                     origin = input.next();
//                 }

//                 System.out.print("Destination: ");
//                 String destination = input.next();

//                 while (!Validator.isNotEmpty(destination)) {
//                     System.out.print("Invalid destination! Enter again: ");
//                     destination = input.next();
//                 }

//                 System.out.print("Departure: ");
//                 String dep = input.next();

//                 while (!Validator.isNotEmpty(dep)) {
//                     System.out.print("Invalid departure! Enter again: ");
//                     dep = input.next();
//                 }

//                 System.out.print("Arrival: ");
//                 String arr = input.next();

//                 while (!Validator.isNotEmpty(arr)) {
//                     System.out.print("Invalid arrival! Enter again: ");
//                     arr = input.next();
//                 }

//                 System.out.print("Price: ");
//                 double price = input.nextDouble();

//                 while (!Validator.isPositive(price)) {
//                     System.out.print("Invalid price! Enter again: ");
//                     price = input.nextDouble();
//                 }

//                 System.out.print("Status: ");
//                 String status = input.next();

//                 while (!Validator.isValidStatus(status)) {
//                     System.out.print("Invalid status! Enter again: ");
//                     status = input.next();
//                 }

//                 Flight f = new Flight(
//                         no,
//                         origin,
//                         destination,
//                         dep,
//                         arr,
//                         price,
//                         status
//                 );

//                 System.out.println(
//                         sys.addFlight(f)
//                                 ? "Flight added!"
//                                 : "Failed to add flight!"
//                 );
//             }

//             // ================= ADD PASSENGER =================
//             else if (choice == 2) {

//                 System.out.print("Name: ");
//                 String name = input.next();

//                 while (!Validator.isNotEmpty(name)) {
//                     System.out.print("Invalid name! Enter again: ");
//                     name = input.next();
//                 }

//                 System.out.print("ID: ");
//                 String id = input.next();

//                 while (sys.findPassenger(id) != null) {
//                     System.out.print("ID exists! Enter again: ");
//                     id = input.next();
//                 }

//                 System.out.print("Age: ");
//                 int age = input.nextInt();

//                 while (!Validator.isValidAge(age)) {
//                     System.out.print("Invalid age! Enter again: ");
//                     age = input.nextInt();
//                 }

//                 System.out.print("Phone: ");
//                 String phone = input.next();

//                 while (!Validator.isNotEmpty(phone)) {
//                     System.out.print("Invalid phone! Enter again: ");
//                     phone = input.next();
//                 }

//                 System.out.print("Passport No: ");
//                 String passport = input.next();

//                 while (!Validator.isNotEmpty(passport)) {
//                     System.out.print("Invalid passport! Enter again: ");
//                     passport = input.next();
//                 }

//                 System.out.print("Nationality: ");
//                 String nationality = input.next();

//                 while (!Validator.isNotEmpty(nationality)) {
//                     System.out.print("Invalid nationality! Enter again: ");
//                     nationality = input.next();
//                 }

//                 Passenger p = new Passenger(
//                         name,
//                         id,
//                         age,
//                         phone,
//                         passport,
//                         nationality
//                 );

//                 System.out.println(
//                         sys.addPassenger(p)
//                                 ? "Passenger added!"
//                                 : "Failed to add passenger!"
//                 );
//             }

//             // ================= BOOK TICKET =================
//             else if (choice == 3) {

//                 String pid;

//                 while (true) {
//                     System.out.print("Passenger ID: ");
//                     pid = input.next();

//                     if (sys.findPassenger(pid) != null)
//                         break;

//                     System.out.println("Invalid Passenger ID!");
//                 }

//                 String fno;

//                 while (true) {
//                     System.out.print("Flight No: ");
//                     fno = input.next();

//                     if (sys.findFlight(fno) != null)
//                         break;

//                     System.out.println("Invalid Flight No!");
//                 }

//                 String seat;

//                 while (true) {
//                     System.out.print("Seat (A1-A100): ");
//                     seat = input.next();

//                     if (!sys.findFlight(fno).isValidSeat(seat)) {
//                         System.out.println("Invalid seat!");
//                     }
//                     else if (sys.findFlight(fno).isSeatBooked(seat)) {
//                         System.out.println("Seat already booked!");
//                     }
//                     else {
//                         break;
//                     }
//                 }

//                 String bookingID = sys.bookTicket(pid, fno, seat);

//                 if (!bookingID.equals("")) {
//                     System.out.println("Your Booking ID: " + bookingID);
//                 }
//             }

//             // ================= CANCEL TICKET =================
//             else if (choice == 4) {

//                 String bid;

//                 while (true) {
//                     System.out.print("Booking ID: ");
//                     bid = input.next();

//                     if (sys.findBooking(bid) != null)
//                         break;

//                     System.out.println("Invalid Booking ID!");
//                 }

//                 sys.cancelTicket(bid);
//             }

//             // ================= SEARCH FLIGHT =================
//             else if (choice == 5) {

//                 String fno;

//                 while (true) {
//                     System.out.print("Flight No: ");
//                     fno = input.next();

//                     if (sys.findFlight(fno) != null)
//                         break;

//                     System.out.println("Invalid Flight No!");
//                 }

//                 sys.FlightDetails(fno);
//             }

//             // ================= SEARCH PASSENGER =================
//             else if (choice == 6) {

//                 String pid;

//                 while (true) {
//                     System.out.print("Passenger ID: ");
//                     pid = input.next();

//                     if (sys.findPassenger(pid) != null)
//                         break;

//                     System.out.println("Invalid Passenger ID!");
//                 }

//                 sys.PassengerDetails(pid);
//             }

//             // ================= SEARCH BOOKING =================
//             else if (choice == 7) {

//                 String bid;

//                 while (true) {
//                     System.out.print("Booking ID: ");
//                     bid = input.next();

//                     if (sys.findBooking(bid) != null)
//                         break;

//                     System.out.println("Invalid Booking ID!");
//                 }

//                 sys.BookingDetails(bid);
//             }

//             // ================= EXIT =================
//             else if (choice == 8) {

//                 System.out.println("Saving data...");
//                 System.out.println("Exiting system...");
//                 break;
//             }

//             else {
//                 System.out.println("Invalid choice!");
//             }
//         }

//         input.close();
//     }
// }