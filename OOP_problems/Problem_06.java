import java.util.ArrayList;
import java.util.List;
class Course {
    private String course_name;
    private String instructor;
    private List<String> students;

    Course(String course_name, String instructor , List<String> students){
        this.course_name = course_name;
        this.instructor = instructor;
        this.students = students;
    }
    public void add_student(String name){
        this.students.add(name);
    }
    public void list_students(){
        
        for(int i =0;i< this.students.size();i++){
            System.out.println("Student "+ i+ " : "+this.students.get(i));
        }
    }
    
}
public class Problem_06{
    public static void main(String[] args) {
        List <String> students = new ArrayList<>();
        students.add ("Maryam");
        students.add("Malak");
        students.add("Mohamed");
        Course c = new Course("English","Maram Taha",students);
        System.out.println("Students List Befor Adding New Student : ");
        c.list_students();
        System.out.println("Students List After Adding New Student : ");
        c.add_student("Ahmed");
        c.list_students();
    }
}
