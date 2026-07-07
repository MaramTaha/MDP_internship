import java.util.ArrayList;
import java.util.List;
class Student {
    private String name;
    private int student_id;
    private List<Float> grades ; 
    
    Student (String name , int student_id, List grades){
        this.name = name ;
        this.student_id = student_id;
        this.grades = grades;

    }
    public String getName(){
        return this.name;
    }
    public int getStudentID (){
        return this.student_id;
    }
    public List getGrades(){
        return this.grades;
    }
    public float calculate_average(){
        float avrg;
        float sum=0 ;
        for (int i =0 ;i < this.grades.size();i++){
            sum += this.grades.get(i);
        }
    
        return sum / (this.grades.size()-1);
    }
}
public class Problem_04{
public static void main(String[] args) {
    List<Float> g = new ArrayList<>();
    g.add(40f);
    g.add(50f);
    g.add(10f);
    g.add(30f);
    Student s = new Student("Maram Taha",2023170568,g);
    System.out.println(s.calculate_average());
}
}