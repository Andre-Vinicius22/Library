import entities.ParkingTicket;
import entities.TicketMotocylce;
import entities.TicketPickup;

void main() {
    ParkingTicket car = new ParkingTicket(3.0);
    System.out.println(car.calculateFare());

    TicketMotocylce moto = new TicketMotocylce(3.0);
    System.out.println(moto.calculateFare(3.0));

    TicketPickup pickup = new TicketPickup(3.0);
    System.out.println(pickup.calculateFare(3.0));
}