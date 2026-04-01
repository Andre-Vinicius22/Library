package entities;

public class TicketMotocylce extends ParkingTicket{

    public TicketMotocylce (double _hoursParked) {
        super(_hoursParked);
    }

    public double calculateFare(double _hoursParked) {
        return _hoursParked * 3.0;
    }
}
