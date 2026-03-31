package entities;

public class Book {
    private String title;
    private String author;
    private boolean available;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.available = true;
    }

    public void toLoan() {
        if(available) {
            this.available = false;
            System.out.printf("Livro: %s  - emprestado com sucesso! %n", this.title);
        } else  {
            System.out.println("livro não disponivel!.");
        }
    }

    public void ReturnBook() {
        if(!available) {
            this.available = true;
            System.out.printf("A Devolução do livro: %s  - feita com sucesso! %n", this.title);
        }
    }

}
