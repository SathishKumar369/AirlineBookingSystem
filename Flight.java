
public class Flight{
     int flightId;
     String origin;
     String destination;
     String date;
     int totalSeats;
     int availableSeats;
    
    public Flight(int flightId, String origin, String destination, String date, int totalSeats){
        
        this.flightId = flightId;
        this.origin = origin;
        this.destination = destination;
        this.date = date;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
    }
}