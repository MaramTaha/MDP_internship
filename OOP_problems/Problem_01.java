class Book {
    private String title;
    private String author;
    private int pages;

    public Book(String title, String author, int pages) {
        this.title = title;
        this.author = author;
        this.pages = pages;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getPages() {
        return pages;
    }
    public String getSummary(){
        String s = "Book details : \nBook Title : " + this.title +"\nBook Author : "+ this.author +"\nBook number of pages : "+this.pages ;
        return s;
    }
}
public class Problem_01 {
    public static void main(String[] args) {
        Book b = new Book("flowers", "Maram Taha", 555);
        System.out.println(b.getSummary());
    }
}
