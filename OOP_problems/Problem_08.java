import java.util.ArrayList;
import java.util.List;
class Library {
    private String name;
    private List<String> books;

    Library(String name , List<String> books){
        this.name = name;
        this.books = books;
    }
    public void add_book(String title){
        this.books.add(title);
    }
    public void list_books(){
        
        for(int i =0;i< this.books.size();i++){
            System.out.println("book "+ i+ " : "+this.books.get(i));
        }
    }
    
}

public class Problem_08 {
     public static void main(String[] args) {
        List <String> books = new ArrayList<>();
        books.add ("M");
        books.add("K");
        books.add("F");
        Library l = new Library("Alex Library",books);
        System.out.println("Books List Befor Adding New Book : ");
        l.list_books();
        System.out.println("Books List After Adding New Book : ");
        l.add_book("H");
        l.list_books();
    }
}
