import java.util.*;

public class AirlineSystem {
    static Scanner scanner = new Scanner(System.in);
    static HashMap<String, User> users = new HashMap<>();
    static TreeMap<Integer, Flight> flights = new TreeMap<>();
    static ArrayList<Ticket> tickets = new ArrayList<>();
    static int ticketCounter = 1;

    public static void main(String[] args) {
        seedData();
        loginMenu();
    }

    static void seedData() {
        users.put("admin", new User("admin", "admin123", "admin"));
        flights.put(101, new Flight(101, "Chennai", "Delhi", "2025-08-10", 100));
        flights.put(102, new Flight(102, "Mumbai", "Bangalore", "2025-08-12", 150));
        flights.put(103, new Flight(103, "Bangalore", "America", "2025-09-10", 180));
        flights.put(104, new Flight(104, "kolkata", "chennai", "2025-09-01", 200));
        flights.put(105, new Flight(105, "Jaipur", "Bangalore", "2025-10-10", 200));
        flights.put(106, new Flight(106, "Assam", "Bangalore", "2025-09-14", 100));
        flights.put(107, new Flight(107, "Chennai", "NewYork", "2025-09-16", 180));
        flights.put(108, new Flight(108, "Newyork", "Bangalore", "2025-09-19", 120));
        flights.put(109, new Flight(102, "Delhi", "Mumbai", "2025-09-22", 130));
        flights.put(110, new Flight(102, "Delhi", "Kolkata", "2025-11-12", 190));





    }

    static void loginMenu() {
        while (true) {
            System.out.println("\n1. Login\n2. Register\n3. Exit");
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> login();
                case 2 -> register();
                case 3 -> {
                    System.out.println("Exiting system. Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    static void register() {
        System.out.print("Enter new username: ");
        String username = scanner.nextLine();
        if (users.containsKey(username)) {
            System.out.println("Username already exists.");
            return;
        }
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        users.put(username, new User(username, password, "passenger"));
        System.out.println("Registration successful.");
    }

    static void login() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        User user = users.get(username);
        if (user != null && user.password.equals(password)) {
            if (user.role.equals("admin")) {
                adminMenu();
            } else {
                passengerMenu(username);
            }
        } else {
            System.out.println("Invalid credentials.");
        }
    }

    static void adminMenu() {
        while (true) {
            System.out.println("\nAdmin Menu:\n1. View Flights\n2. Add Flight\n3. Logout");
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> viewFlights();
                case 2 -> addFlight();
                case 3 -> {
                    System.out.println("Logging out...");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    static void passengerMenu(String username) {
        while (true) {
            System.out.println("\nPassenger Menu:\n1. View Flights\n2. Book Ticket\n3. My Tickets\n4. Logout");
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> viewFlights();
                case 2 -> bookTicket(username);
                case 3 -> viewTickets(username);
                case 4 -> {
                    System.out.println("Logging out...");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    static void viewFlights() {
        if (flights.isEmpty()) {
            System.out.println("No flights available.");
            return;
        }
        System.out.println("Available Flights:");
        for (Flight flight : flights.values()) {
            System.out.printf("ID: %d | From: %s | To: %s | Date: %s | Available Seats: %d\n",
                    flight.flightId, flight.origin, flight.destination, flight.date, flight.availableSeats);
        }
    }

    static void addFlight() {
        System.out.print("Enter Flight ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter Origin: ");
        String origin = scanner.nextLine();
        System.out.print("Enter Destination: ");
        String destination = scanner.nextLine();
        System.out.print("Enter Date (YYYY-MM-DD): ");
        String date = scanner.nextLine();
        System.out.print("Enter Total Seats: ");
        int seats = scanner.nextInt();
        scanner.nextLine();

        flights.put(id, new Flight(id, origin, destination, date, seats));
        System.out.println("Flight added successfully.");
    }

    static void bookTicket(String username) {
        viewFlights();
        System.out.print("Enter Flight ID to book: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Flight flight = flights.get(id);
        if (flight != null && flight.availableSeats > 0) {
            flight.availableSeats--;
            tickets.add(new Ticket(ticketCounter++, username, id));
            System.out.println("Ticket booked successfully.");
        } else {
            System.out.println("Invalid flight ID or no seats available.");
        }
    }

    static void viewTickets(String username) {
        boolean found = false;
        System.out.println("\nYour Tickets:");
        for (Ticket ticket : tickets) {
            if (ticket.username.equals(username)) {
                Flight flight = flights.get(ticket.flightId);
                if (flight != null) {
                    System.out.printf("Ticket ID: %d | Flight ID: %d | From: %s | To: %s | Date: %s\n",
                            ticket.ticketId, flight.flightId, flight.origin, flight.destination, flight.date);
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("No tickets found.");
        }
    }
}
