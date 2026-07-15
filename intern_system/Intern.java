package intern_system;

import java.util.ArrayList;
import java.util.List;

public class Intern {
    private int ID;
    private String email;
    // private boolean exist;
    public List<Course> courses = new ArrayList<>();   

    public Intern(int ID, String email) {
        this.ID = ID;
        this.email = email;
        // this.exist = true;
    }

    public int getID() {
        return this.ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String e) {
        this.email = e;
    }

    // public boolean getExist() {
    //     return this.exist;
    // }
    public static Intern getIntern(int id){
        
            for ( Intern i : Main.interns){
                if (i.getID()== id){
                    return i;
                }
            }
       
            System.out.println("Intern does not exist");
            return null;
        
    }
    public void getCourses (){
        if(this.courses.isEmpty()){
            System.out.println ("Intern is not enrolled in any courses");
        }
        else {
            for (Course course : this.courses) {
                System.out.println("Course ID: " + course.getCourseId() + ", Capacity: " + course.getCapacity());
            }
        }
    }
    
    

}
