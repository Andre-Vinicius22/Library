import entities.Transaction;

void main() {
    Transaction t1 = new Transaction("TRX-001", 150.00);
    t1.processPayment(500.00);
    System.out.println("Status final T1: " + t1.getStatus());

    System.out.println("---");

    Transaction t2 = new Transaction("TRX-002", 1000.00);
    t2.processPayment(500.00);
    System.out.println("Status final T2: " + t2.getStatus());

    System.out.println("---");

    Transaction t3 = new Transaction("TRX-003", -50.00);
    System.out.println("Valor registrado T3: " + t3.getValue());
}