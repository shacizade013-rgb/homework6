package homework6;
import java.util.ArrayList;
import java.util.List;

public class Library<T extends Library.Section> {
    private List<T> sections = new ArrayList<>();
    void addSection(T section) {
        sections.add(section);
    }
    void displayAllSections() {
        for (T section : sections) {
            System.out.println("Section: " + section.getName());
            section.displayBooks();
        }
    }
    class Book {
        private String title;
        private String author;
        private int year;
        Book(String title, String author, int year) {
            this.title = title;
            this.author = author;
            this.year = year;
        }

        @Override
        public String toString(){
            return "-Book Title: " + title + ", Author: " + author + ", Year: " + year;
        }

        public int getYear() {
            return year;
        }

        public String getTitle(){
            return title;
        }
        public String getAuthor(){
            return author;
        }
    }
    static class Section {
        private String name;
        private List<Library<?>.Book> books = new ArrayList<Library<?>.Book>();

        public Section(String fiction) {
            this.name = fiction;
        }

        public String getName() {
            return name;
        }


        void addBook(Library<?>.Book book){
            books.add(book);
        }
        void displayBooks() {
            for (Library<?>.Book book : books) {
                System.out.println(book);
            }
        }

        public String getBooks(){
            return name;
        }
    }
    public void filterBooks(BookFilter filter) {

    }

}
