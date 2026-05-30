class Author {
    private String firstName;
    private String lastName;

    public Author(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }
}

class Book {
    private String title;
    private Author author;
    private int publicationYear;

    public Book(String title, Author author, int publicationYear) {
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
    }

    public String getTitle() {
        return title;
    }

    public Author getAuthor() {
        return author;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }
}

class LibraryApp {
    public static void main(String[] args) {
        Author authorOne = new Author("Михаил", "Булгаков");
        Author authorTwo = new Author("Александр", "Пушкин");

        Book bookOne = new Book("Мастер и Маргарита", authorOne, 1966);
        Book bookTwo = new Book("Евгений Онегин", authorTwo, 1833);

        String output = "";
        output += "Книга 1: " + bookOne.getTitle() + ", автор: " + bookOne.getAuthor().getFirstName()
                + " " + bookOne.getAuthor().getLastName() + ", год: " + bookOne.getPublicationYear() + "\n";
        output += "Книга 2: " + bookTwo.getTitle() + ", автор: " + bookTwo.getAuthor().getFirstName()
                + " " + bookTwo.getAuthor().getLastName() + ", год: " + bookTwo.getPublicationYear() + "\n";

        bookOne.setPublicationYear(1967);

        output += "После изменения года публикации первой книги:\n";
        output += "Книга 1: " + bookOne.getTitle() + ", автор: " + bookOne.getAuthor().getFirstName()
                + " " + bookOne.getAuthor().getLastName() + ", год: " + bookOne.getPublicationYear() + "\n";
        output += "Книга 2: " + bookTwo.getTitle() + ", автор: " + bookTwo.getAuthor().getFirstName()
                + " " + bookTwo.getAuthor().getLastName() + ", год: " + bookTwo.getPublicationYear();

        System.out.println(output);
    }
}