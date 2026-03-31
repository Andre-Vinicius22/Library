import entities.Book;

void main() {

    Book blueBook = new Book("Domain-Driven Design", "Eric Evans");

    System.out.println(" ");

    System.out.println("Metodo para pegar um livro emprestado!...");
    blueBook.toLoan();

    System.out.println(" ");

    System.out.println("Metodo para devolver um livro!...");
    blueBook.ReturnBook();
}