import java.util.*;
import java.time.LocalDateTime;

// Model class for Movie
class Movie {
    int id;
    String title;
    String genre;
    String language;
    String showtime;
    double price;
    int availableSeats;

    Movie(int id, String title, String genre, String language, String showtime, double price, int availableSeats) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.language = language;
        this.showtime = showtime;
        this.price = price;
        this.availableSeats = availableSeats;
    }
}

// Model class for Booking
class Booking {
    int bookingId;
    String userName;
    Movie movie;
    int seatsBooked;
    double totalCost;
    LocalDateTime bookingTime;

    Booking(int bookingId, String userName, Movie movie, int seatsBooked) {
        this.bookingId = bookingId;
        this.userName = userName;
        this.movie = movie;
        this.seatsBooked = seatsBooked;
        this.totalCost = seatsBooked * movie.price;
        this.bookingTime = LocalDateTime.now();
    }
}

public class Main {

    private static List<Movie> movies = new ArrayList<>();
    private static List<Booking> bookings = new ArrayList<>();
    private static int bookingCounter = 1;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Initialize some movies
        movies.add(new Movie(1, "Inception", "Sci-Fi", "English", "6:00 PM", 250, 20));
        movies.add(new Movie(2, "RRR", "Action", "Telugu", "8:00 PM", 200, 25));
        movies.add(new Movie(3, "KGF 2", "Action", "Kannada", "9:00 PM", 180, 30));
        movies.add(new Movie(4, "Interstellar", "Sci-Fi", "English", "7:00 PM", 270, 15));

        int choice;
        do {
            System.out.println("\n==============================");
            System.out.println("🎬 MOVIE TICKET BOOKING SYSTEM");
            System.out.println("==============================");
            System.out.println("1. View Movies");
            System.out.println("2. Book Tickets");
            System.out.println("3. View My Bookings");
            System.out.println("4. Cancel Booking");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    displayMovies();
                    break;
                case 2:
                    bookTicket(sc);
                    break;
                case 3:
                    showBookings();
                    break;
                case 4:
                    cancelBooking(sc);
                    break;
                case 5:
                    System.out.println("Thank you for using the Movie Booking System! 🎟️");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 5);
        sc.close();
    }

    // Display all movies
    private static void displayMovies() {
        System.out.println("\nAvailable Movies:");
        System.out.println("-------------------------------------------------------------");
        System.out.printf("%-5s %-20s %-10s %-10s %-10s %-10s\n",
                "ID", "Title", "Genre", "Lang", "Showtime", "Price");
        System.out.println("-------------------------------------------------------------");
        for (Movie m : movies) {
            System.out.printf("%-5d %-20s %-10s %-10s %-10s ₹%.2f (%d seats left)\n",
                    m.id, m.title, m.genre, m.language, m.showtime, m.price, m.availableSeats);
        }
        System.out.println("-------------------------------------------------------------");
    }

    // Book ticket
    private static void bookTicket(Scanner sc) {
        displayMovies();
        System.out.print("\nEnter Movie ID to book: ");
        int movieId = sc.nextInt();
        Movie selectedMovie = null;

        for (Movie m : movies) {
            if (m.id == movieId) {
                selectedMovie = m;
                break;
            }
        }

        if (selectedMovie == null) {
            System.out.println("❌ Invalid Movie ID!");
            return;
        }

        System.out.print("Enter your name: ");
        sc.nextLine(); // consume newline
        String name = sc.nextLine();
        System.out.print("How many seats would you like to book? ");
        int seats = sc.nextInt();

        if (seats > selectedMovie.availableSeats) {
            System.out.println("❌ Only " + selectedMovie.availableSeats + " seats available!");
            return;
        }

        selectedMovie.availableSeats -= seats;
        Booking booking = new Booking(bookingCounter++, name, selectedMovie, seats);
        bookings.add(booking);

        System.out.println("\n✅ Booking Successful!");
        System.out.println("Booking ID: " + booking.bookingId);
        System.out.println("Movie: " + booking.movie.title);
        System.out.println("Seats: " + booking.seatsBooked);
        System.out.println("Total Amount: ₹" + booking.totalCost);
        System.out.println("Time: " + booking.bookingTime);
    }

    // Show bookings
    private static void showBookings() {
        if (bookings.isEmpty()) {
            System.out.println("\nNo bookings yet!");
            return;
        }
        System.out.println("\nYour Bookings:");
        System.out.println("-------------------------------------------------------------");
        for (Booking b : bookings) {
            System.out.println("Booking ID: " + b.bookingId);
            System.out.println("Name: " + b.userName);
            System.out.println("Movie: " + b.movie.title);
            System.out.println("Seats: " + b.seatsBooked);
            System.out.println("Amount: ₹" + b.totalCost);
            System.out.println("Booked On: " + b.bookingTime);
            System.out.println("-------------------------------------------------------------");
        }
    }

    // Cancel booking
    private static void cancelBooking(Scanner sc) {
        System.out.print("\nEnter Booking ID to cancel: ");
        int id = sc.nextInt();
        Booking toCancel = null;

        for (Booking b : bookings) {
            if (b.bookingId == id) {
                toCancel = b;
                break;
            }
        }

        if (toCancel == null) {
            System.out.println("❌ No booking found with ID: " + id);
            return;
        }

        toCancel.movie.availableSeats += toCancel.seatsBooked;
        bookings.remove(toCancel);
        System.out.println("✅ Booking ID " + id + " has been cancelled. Refund processed!");
    }
}
