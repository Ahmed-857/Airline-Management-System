import javax.swing.*;
import java.awt.*;

// ===================== GUI CLASSES =======================

// ================= MAIN MENU GUI =================
class MainMenuGUI extends JFrame {

    AirlineSystem sys;

    MainMenuGUI(AirlineSystem s) {
        sys = s;

        // ================= WINDOW DESIGN =================
        setTitle("Airline Management System");
        setSize(500, 500);
        setLocationRelativeTo(null);           // placing window on centre of screen
        setDefaultCloseOperation(EXIT_ON_CLOSE);  // closes program on exiting window

        // ================= COLORS =================
        Color bgColor = new Color(230, 236, 245);
        Color panelColor = Color.WHITE;
        Color buttonColor = new Color(41, 64, 89);

        // ================= FONTS =================
        Font titleFont = new Font("Segoe UI", Font.BOLD, 24);
        Font buttonFont = new Font("Segoe UI", Font.PLAIN, 16);

        // ================= MAIN PANEL =================
        JPanel mainPanel = new JPanel();      // main container panel for the whole window
        mainPanel.setBackground(bgColor);     
        mainPanel.setLayout(new BorderLayout(20, 20)); // layout divides panel in 5 areas and 20 is the gap between them in horizontal and vertical direction

        // ================= TITLE PANEL =================
        JPanel titlePanel = new JPanel();     // panel for title only
        titlePanel.setBackground(bgColor);

        JLabel title = new JLabel("AIRLINE MANAGEMENT SYSTEM"); // title text

        title.setFont(titleFont); // set font of title
        titlePanel.add(title);  // add title to title panel

        // ================= CENTER PANEL =================
        JPanel centerPanel = new JPanel();      // panbel for buttons only
        centerPanel.setBackground(panelColor);

        centerPanel.setBorder(                    // adds padding around the panel to centrallize the buttons
                BorderFactory.createEmptyBorder(
                        30, 40, 30, 40
                )
        );

        centerPanel.setLayout(     // grid layout 5 columns are 5 buttons and vertical and horizontal gap between buttons is 10
                new GridLayout(5, 1, 10, 10)
        );

        // ================= BUTTONS =================
        JButton addFlightBtn = new JButton("Add Flight");
        JButton addPassengerBtn = new JButton("Add Passenger");
        JButton bookingBtn = new JButton("Booking");
        JButton searchBtn = new JButton("Search");
        JButton exitBtn = new JButton("Exit");

        // ================= BUTTON DESIGN =================
        JButton[] buttons = {  // storing all buttons in array so its easier to design them all in one loop
                addFlightBtn,
                addPassengerBtn,
                bookingBtn,
                searchBtn,
                exitBtn
        };

        for (JButton btn : buttons) { // loops through every button one by one and applies design

            btn.setBackground(buttonColor);
            btn.setForeground(Color.WHITE);
            btn.setFont(buttonFont);

            btn.setFocusPainted(false);  // removes the focus border around button when clicked

            btn.setBorder( // this add internal padding in button to make text more centered and button bigger
                    BorderFactory.createEmptyBorder(
                            10, 10, 10, 10
                    )
            );

            centerPanel.add(btn);  // add button to center panel
        }

        // ================= PANEL ADDING =================
        mainPanel.add( // add title panel to main panel in north area
                titlePanel,
                BorderLayout.NORTH
        );

        mainPanel.add( // add center panel to main panel in center area
                centerPanel,
                BorderLayout.CENTER
        );

        add(mainPanel); // add main panel to frame

        // ================= TECHNICAL LOGIC =================
        addFlightBtn.addActionListener (e -> new AddFlightGUI(sys));       // on click of add flight button it opens add flight GUI and passes the system object to it to use its functions
        addPassengerBtn.addActionListener (e -> new AddPassengerGUI(sys)); // same as above
        bookingBtn.addActionListener (e -> new BookingGUI(sys));           // same as above
        searchBtn.addActionListener (e -> new SearchGUI(sys));             // same as above
        exitBtn.addActionListener (e -> System.exit(0));          // on click of exit button it exits the whole program

        setVisible(true); // makes the window visible
        }

}

// ================= ADD FLIGHT GUI =================
class AddFlightGUI extends JFrame {

    AirlineSystem sys;

    AddFlightGUI(AirlineSystem s) {
        sys = s;

        // ================= WINDOW DESIGN =================
        setTitle("Add Flight");
        setSize(500, 500);
        setLocationRelativeTo(null);

        // ================= COLORS =================
        Color bgColor = new Color(230, 236, 245);
        Color panelColor = Color.WHITE;
        Color buttonColor = new Color(41, 64, 89);

        // ================= FONTS =================
        Font titleFont = new Font(
                "Segoe UI",
                Font.BOLD,
                22
        );

        Font fieldFont = new Font(
                "Segoe UI",
                Font.PLAIN,
                14
        );

        // ================= MAIN PANEL =================
        JPanel mainPanel = new JPanel();

        mainPanel.setBackground (bgColor);
        mainPanel.setLayout (new BorderLayout(20, 20));

        // ================= TITLE PANEL =================
        JPanel titlePanel = new JPanel(); // panel for title only
        titlePanel.setBackground(bgColor);

        JLabel title = new JLabel("ADD FLIGHT");

        title.setFont(titleFont);
        titlePanel.add(title);  // add title to title panel

        // ================= FORM PANEL =================
        JPanel formPanel = new JPanel();

        formPanel.setBackground(panelColor);

        formPanel.setBorder(
                BorderFactory.createEmptyBorder(25, 30, 25, 30)
        );

        formPanel.setLayout(
                new GridLayout(8, 2, 10, 10)
        );

        // ================= INPUT FIELDS =================
        JTextField flightNoField = new JTextField();
        JTextField originField =new JTextField();
        JTextField destinationField = new JTextField();
        JTextField departureField = new JTextField();
        JTextField arrivalField = new JTextField();
        JTextField priceField = new JTextField();

        String[] statusList = {
                "Scheduled",
                "Delayed",
                "Cancelled",
                "Departed"
        };

        JComboBox<String> statusBox = new JComboBox<>(statusList); // dropdown box for flight status with predefined options

        // ================= FIELD DESIGN =================
        JTextField[] fields = { // array of all text fields to apply design in one loop
                flightNoField,
                originField,
                destinationField,
                departureField,
                arrivalField,
                priceField
        };

        for (JTextField field : fields) {
            field.setFont(fieldFont);
        }

        statusBox.setFont(fieldFont);

        // ================= BUTTONS =================
        JButton addBtn = new JButton("Add Flight");
        JButton clearBtn = new JButton("Clear");

        JButton[] buttons = {
                addBtn,
                clearBtn
        };

        for (JButton btn : buttons) {

            btn.setBackground(buttonColor);
            btn.setForeground(Color.WHITE);

            btn.setFont(fieldFont);

            btn.setFocusPainted(false);
        }

        // ================= FORM ADDING =================
        formPanel.add (new JLabel("Flight No"));
        formPanel.add(flightNoField);

        formPanel.add (new JLabel("Origin"));
        formPanel.add(originField);

        formPanel.add (new JLabel("Destination"));
        formPanel.add(destinationField);

        formPanel.add (new JLabel("Departure"));
        formPanel.add(departureField);

        formPanel.add (new JLabel("Arrival"));
        formPanel.add(arrivalField);

        formPanel.add (new JLabel("Price"));
        formPanel.add(priceField);

        formPanel.add (new JLabel("Status"));
        formPanel.add(statusBox);

        formPanel.add(addBtn);
        formPanel.add(clearBtn);

        // ================= PANEL ADDING =================
        mainPanel.add(
                titlePanel,
                BorderLayout.NORTH
        );

        mainPanel.add(
                formPanel,
                BorderLayout.CENTER
        );

        add(mainPanel);

        // ================= TECHNICAL LOGIC =================
        addBtn.addActionListener(e -> {

            try {
                String flightNo = flightNoField.getText();

                if (sys.findFlight(flightNo) != null) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Flight already exists!"
                    );

                    return;
                }

                double price =
                        Double.parseDouble(   // convert price text to double because getText() always returns a string
                                priceField.getText()
                        );

                if (!Validator.isPositive(price)) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Invalid price!"
                    );

                    return;
                }

                Flight flight = new Flight(

                        flightNo,
                        originField.getText(),
                        destinationField.getText(),
                        departureField.getText(),
                        arrivalField.getText(),
                        price,

                        statusBox.getSelectedItem().toString() // get the selected status from dropdown and convert it to string because getSelectedItem() returns an object
                );

                if (sys.addFlight(flight)) // passes the flight object to system to add to flight function and checks if it was added successfully or not and shows message accordingly
                    JOptionPane.showMessageDialog(
                            this,
                            "Flight added successfully!"
                    );

                else

                    JOptionPane.showMessageDialog(
                            this,"Failed to add flight!"
                    );

            }

            catch (Exception ex) { // if there is any error in input like price is not a number or any field is empty it will show invalid input message
                JOptionPane.showMessageDialog(
                        this,"Invalid input!"
                );
            }
        });

        clearBtn.addActionListener(e -> { // on click of clear button it clears all the input fields and reset the dropdown to first option

            flightNoField.setText("");
            originField.setText("");
            destinationField.setText("");
            departureField.setText("");
            arrivalField.setText("");
            priceField.setText("");
        });

        setVisible(true); // makes the window visible
    }
}


// ================= ADD PASSENGER GUI =================
class AddPassengerGUI extends JFrame {

    AirlineSystem sys;

    AddPassengerGUI(AirlineSystem s) {
        sys = s;

        // ================= WINDOW DESIGN =================
        setTitle("Add Passenger");
        setSize(500, 500);
        setLocationRelativeTo(null);

        // ================= COLORS =================
        Color bgColor = new Color(230,236,245);
        Color panelColor = Color.WHITE;
        Color buttonColor = new Color(41,64,89);

        // ================= FONTS =================
        Font titleFont = new Font(
                "Segoe UI",
                Font.BOLD,
                22
        );

        Font fieldFont = new Font(
                "Segoe UI",
                Font.PLAIN,
                14
        );

        // ================= MAIN PANEL =================
        JPanel mainPanel = new JPanel();

        mainPanel.setBackground(bgColor);
        mainPanel.setLayout(   // to centralize the panel and give gap between title and form
                new BorderLayout(20,20)
        );

        // ================= TITLE PANEL =================
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(bgColor);

        JLabel title = new JLabel("ADD PASSENGER");

        title.setFont(titleFont);
        titlePanel.add(title);

        // ================= FORM PANEL =================
        JPanel formPanel = new JPanel();

        formPanel.setBackground(panelColor);

        formPanel.setBorder(
                BorderFactory.createEmptyBorder ( 25,30,25,30)
        );

        formPanel.setLayout (new GridLayout(7,2,10,10));

        // ================= INPUT FIELDS =================
        JTextField nameField = new JTextField();
        JTextField idField = new JTextField();
        JTextField ageField = new JTextField();
        JTextField phoneField = new JTextField();
        JTextField passportField = new JTextField();
        JTextField nationalityField = new JTextField();

        JTextField[] fields = {
                nameField,
                idField,
                ageField,
                phoneField,
                passportField,
                nationalityField
        };

        for (JTextField field : fields)
            field.setFont(fieldFont);

        // ================= BUTTONS =================
        JButton addBtn = new JButton("Add Passenger");
        JButton clearBtn = new JButton("Clear");
        JButton[] buttons = {
                addBtn,
                clearBtn
        };

        for (JButton btn : buttons) {

            btn.setBackground(buttonColor);
            btn.setForeground(Color.WHITE);
            btn.setFont(fieldFont);
            btn.setFocusPainted(false);
        }

        // ================= FORM ADDING =================
        formPanel.add(new JLabel("Name"));
        formPanel.add(nameField);

        formPanel.add(new JLabel("ID"));
        formPanel.add(idField);

        formPanel.add(new JLabel("Age"));
        formPanel.add(ageField);

        formPanel.add(new JLabel("Phone"));
        formPanel.add(phoneField);

        formPanel.add(new JLabel("Passport"));
        formPanel.add(passportField);

        formPanel.add(new JLabel("Nationality"));
        formPanel.add(nationalityField);

        formPanel.add(addBtn);
        formPanel.add(clearBtn);

        // ================= PANEL ADDING =================
        mainPanel.add(
                titlePanel,
                BorderLayout.NORTH
        );

        mainPanel.add(
                formPanel,
                BorderLayout.CENTER
        );

        add(mainPanel);

        // ================= TECHNICAL LOGIC =================
        addBtn.addActionListener(e -> {

            try {
                String name = nameField.getText();
                String id = idField.getText();

                int age = Integer.parseInt(ageField.getText());

                if (!Validator.isNotEmpty(name)) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Invalid name!"
                    );
                    return;
                }

                if (sys.findPassenger(id)!= null) {
                    JOptionPane.showMessageDialog(
                            this,
                            "ID already exists!"
                    );
                    return;
                }

                if (!Validator.isValidAge(age)) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Invalid age!"
                    );
                    return;
                }

                if (!Validator.isNotEmpty(phoneField.getText())) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Invalid phone!"
                    );
                    return;
                }

                if (!Validator.isNotEmpty(passportField.getText())) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Invalid passport!"
                    );
                    return;
                }

                if (!Validator.isNotEmpty(nationalityField.getText())) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Invalid nationality!"
                    );
                    return;
                }

                Passenger p =
                        new Passenger(
                        name,
                        id,
                        age,
                        phoneField.getText(),
                        passportField.getText(),
                        nationalityField.getText()
                );

                if (sys.addPassenger(p))
                    JOptionPane.showMessageDialog(
                            this,
                            "Passenger added!"
                    );

                else
                    JOptionPane.showMessageDialog(
                            this,
                            "Failed!"
                    );
            }

            catch (Exception ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "Error in input!"
                );
            }
        });

        clearBtn.addActionListener(e -> {
            nameField.setText("");
            idField.setText("");
            ageField.setText("");
            phoneField.setText("");
            passportField.setText("");
            nationalityField.setText("");
        });

        setVisible(true);
    }
}

// ================= BOOKING GUI =================
class BookingGUI extends JFrame {

    AirlineSystem sys;

    BookingGUI(AirlineSystem s) {
        sys = s;

        // ================= WINDOW DESIGN =================
        setTitle("Booking");
        setSize(500, 420);
        setLocationRelativeTo(null);

        // ================= COLORS =================
        Color bgColor = new Color(230,236,245);
        Color panelColor = Color.WHITE;
        Color buttonColor = new Color(41,64,89);

        // ================= FONTS =================
        Font titleFont = new Font(
                "Segoe UI",
                Font.BOLD,
                22
        );

        Font fieldFont = new Font(
                "Segoe UI",
                Font.PLAIN,
                14
        );

        // ================= MAIN PANEL =================
        JPanel mainPanel = new JPanel();

        mainPanel.setBackground(bgColor);
        mainPanel.setLayout (new BorderLayout(20,20));

        // ================= TITLE PANEL =================
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(bgColor);

        JLabel title = new JLabel("BOOKING");

        title.setFont(titleFont);
        titlePanel.add(title);

        // ================= FORM PANEL =================
        JPanel formPanel = new JPanel();

        formPanel.setBackground(panelColor);
        formPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        25,30,25,30
                )
        );

        formPanel.setLayout (new GridLayout(5,2,10,10));

        // ================= INPUT FIELDS =================
        JTextField passengerIdField = new JTextField();
        JTextField flightNoField = new JTextField();
        JTextField seatField = new JTextField();

        JTextField[] fields = {
                passengerIdField,
                flightNoField,
                seatField
        };

        for (JTextField field : fields)
            field.setFont(fieldFont);

        // ================= BUTTONS =================
        JButton bookBtn = new JButton("Book Ticket");
        JButton cancelBtn = new JButton("Cancel Booking");

        JButton[] buttons = {
                bookBtn,
                cancelBtn
        };

        for (JButton btn : buttons) {
            btn.setBackground(buttonColor);
            btn.setForeground(Color.WHITE);
            btn.setFont(fieldFont);
            btn.setFocusPainted(false);
        }

        // ================= FORM ADDING =================
        formPanel.add (new JLabel("Passenger ID"));
        formPanel.add (passengerIdField);

        formPanel.add (new JLabel("Flight No"));
        formPanel.add (flightNoField);

        formPanel.add (new JLabel("Seat (A1-A100)"));
        formPanel.add (seatField);

        formPanel.add (bookBtn);
        formPanel.add (cancelBtn);

        // ================= PANEL ADDING =================
        mainPanel.add(
                titlePanel,
                BorderLayout.NORTH
        );

        mainPanel.add(
                formPanel,
                BorderLayout.CENTER
        );

        add(mainPanel); // add main panel to frame

        // ================= BOOK TICKET =================
        bookBtn.addActionListener(e -> {

            String passengerId = passengerIdField.getText();
            String flightNo = flightNoField.getText();
            String seat = seatField.getText();
            Passenger p = sys.findPassenger(passengerId);

            if (p == null) { // check if passenger exists or not if not show error message
                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Passenger ID!"
                );
                return;
            }

            Flight f = sys.findFlight(flightNo);

            if (f == null) { // check if flight exists or not if not show error message
                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Flight No!"
                );
                return;
            }

            if (!f.isValidSeat(seat)) { // check if seat is in valid format and range or not if not show error message
                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Seat!"
                );
                return;
            }

            if (f.isSeatBooked(seat)) { // check if seat is already booked or not if yes show error message
                JOptionPane.showMessageDialog(
                        this,
                        "Seat already booked!"
                );
                return;
            }

            String bookingId =
                    sys.bookTicket(
                            passengerId,
                            flightNo,
                            seat
                    );

            if (!bookingId.equals("")) {
                JOptionPane.showMessageDialog(
                        this,
                        "Booked Successfully!\nID: "+ bookingId
                );
            }
        });

        // ================= CANCEL BOOKING =================
        cancelBtn.addActionListener(e -> {

            String bookingId =
                        JOptionPane.showInputDialog(
                            this,
                            "Enter Booking ID:"
                    );

            if (bookingId == null || bookingId.trim().isEmpty()) // if user cancels the input dialog or enters empty booking id show error message and return
                return;

            Booking booking = sys.findBooking (bookingId);

            if (booking == null) {
                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Booking ID!"
                );
                return;
            }

            if (sys.cancelTicket(bookingId)) {
                JOptionPane.showMessageDialog(
                        this,
                        "Booking Cancelled!"
                );
            }
        });

        setVisible(true);
    }
}

// ================= SEARCH GUI =================
class SearchGUI extends JFrame {

    AirlineSystem sys;

    SearchGUI(AirlineSystem s) {
        sys = s;

        // ================= WINDOW DESIGN =================
        setTitle("Search");
        setSize(550, 450);
        setLocationRelativeTo(null);

        // ================= COLORS =================
        Color bgColor = new Color(230,236,245);
        Color panelColor = Color.WHITE;
        Color buttonColor = new Color(41,64,89);

        // ================= FONTS =================
        Font titleFont = new Font(
                "Segoe UI",
                Font.BOLD,
                22
        );

        Font buttonFont = new Font(
                "Segoe UI",
                Font.PLAIN,
                14
        );

        // ================= MAIN PANEL =================
        JPanel mainPanel = new JPanel();

        mainPanel.setBackground(bgColor);
        mainPanel.setLayout (new BorderLayout(20,20));

        // ================= TITLE =================
        JPanel titlePanel = new JPanel();

        titlePanel.setBackground(bgColor);

        JLabel title = new JLabel("SEARCH PANEL");

        title.setFont(titleFont);
        titlePanel.add(title);

        // ================= BUTTON PANEL =================
        JPanel buttonPanel = new JPanel();

        buttonPanel.setBackground(panelColor);
        buttonPanel.setLayout (new GridLayout(3,1,10,10));

        buttonPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        20,20,20,20
                )
        );

        JButton flightBtn = new JButton("Search Flight");
        JButton passengerBtn = new JButton("Search Passenger");
        JButton bookingBtn = new JButton("Search Booking");

        JButton[] buttons = {
                flightBtn,
                passengerBtn,
                bookingBtn
        };

        for (JButton btn : buttons) {
            btn.setBackground(buttonColor);
            btn.setForeground(Color.WHITE);

            btn.setFont(buttonFont);
            btn.setFocusPainted(false); 
        }
        buttonPanel.add(flightBtn);
        buttonPanel.add(passengerBtn);
        buttonPanel.add(bookingBtn);

        // ================= OUTPUT AREA =================
        JTextArea output = new JTextArea();

        output.setEditable(false); // user cannot edit the output area it is only for displaying search results

        output.setFont(
                new Font("Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        JScrollPane scroll = new JScrollPane(output); // this allows output area to have scroll bar when there is more text than it can display

        // ================= PANEL ADDING =================
        mainPanel.add(
                titlePanel,
                BorderLayout.NORTH
        );

        mainPanel.add(
                buttonPanel,
                BorderLayout.WEST
        );

        mainPanel.add(
                scroll,
                BorderLayout.CENTER
        );
        
        add(mainPanel);

        // ================= SEARCH LOGIC =================
        flightBtn.addActionListener(e -> {

            String no =
                    JOptionPane.showInputDialog(
                            this,
                            "Enter Flight No"
                    );

            if (no == null || no.trim().isEmpty()) // if user cancels the input dialog or enters empty flight no show error message and return
                return;

            Flight f = sys.findFlight(no);

            output.setText( // if flight is found display its details otherwise show not found message
                    (f != null)
                            ? f.getdetails()
                            : "Flight Not Found"
            );
        });

        passengerBtn.addActionListener(e -> {

            String id =
                    JOptionPane.showInputDialog(
                            this,
                            "Enter Passenger ID"
                    );

            if (id == null || id.trim().isEmpty())
                return;

            Passenger p = sys.findPassenger(id);

            output.setText(
                    (p != null)
                            ? p.getdetails()
                            : "Passenger Not Found"
            );
        });

        bookingBtn.addActionListener(e -> {
            String id =
                    JOptionPane.showInputDialog(
                            this,
                            "Enter Booking ID"
                    );

            if (id == null || id.trim().isEmpty())
                return;

            Booking b = sys.findBooking(id);

            output.setText(
                    (b != null)
                            ? b.getdetails()
                            : "Booking Not Found"
            );
        });
        setVisible(true);
    }
}