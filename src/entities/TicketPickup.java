package entities;

public class TicketPickup extends ParkingTicket {
    public TicketPickup(double hoursParked) {
        super(hoursParked);
    }

    public double calculateFare(double _hoursParked) {
        return _hoursParked * 10.0;
    }
}
