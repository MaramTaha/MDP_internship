class Teacher {
    private String name;
    private String subject;
    private int years_of_experience;
    Teacher (String name , String subject , int year_of_experience){
        this.name = name ;
        this.subject= subject;
        this.years_of_experience= year_of_experience;
    }
    public void introduce(){
        System.out.println("Welcom to Ms."+ this.name+ " "+ this.subject+ " Course ");
    }
}
public class Problem_10{
    public static void main(String [] args){
        Teacher t = new Teacher("Maram Taha", "OOP", 3);
        t.introduce();
    }
}