package entities;

public class ParkingTicket {
    protected double hoursParked;

    public ParkingTicket (double hoursParked) {
        this.hoursParked = hoursParked;
    }

    public double calculateFare() {
        return this.hoursParked * 5.0;
    }
}
