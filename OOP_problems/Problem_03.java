class Movie{
    private String title;
    private String director;
    private int year;

    public Movie(String title , String director, int year) {
        this.title = title;
        this.director = director;
        this.year = year;
    }

    public String getTitle (){
        return this.title;
    }

    public String getDirector(){
        return this.director;
    }

    public int getYear(){
        return this.year;
    }
    
    public void display_info(){
        System.out.println("Movie Title : "+ this.title+"\nMovie Director : "+ this.director+ "\nMovie Year : "+ this.year);
    }
    
}
public class Problem_03{
    public static void main(String[] args) {
        Movie m = new Movie ("Split", "Maram Taha", 2017);
        m.display_info();
    }

}