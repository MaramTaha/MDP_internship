package intern_system;
import java.util.ArrayList;
import java.util.List;
public class Course {
    private int courseId;
    private int capacity;
    private List <Intern>enrolledInterns = new ArrayList<>();
    // private int enrolledCount=0 ;
    private boolean isActive = true ;

    public Course(int courseId, int capacity) {
        this.courseId = courseId;
        this.capacity = capacity;
        //this.enrolledCount = 0;
        //this.isActive = true;
    }

    public int getCourseId() {
        return courseId;
    }

    public int getCapacity() {
        return capacity;
    }

    // public void setCapacity(int newCapacity) {
    //     if (newCapacity < enrolledCount) {
    //         System.out.println("newCapacity < enrolled count");
    //     }
    //     this.capacity = newCapacity;
    //     this.enrolledInterns = new ArrayList<>(newCapacity);
    // }

    public List<Intern> getInterns() {
        return enrolledInterns;
    }
    
    public boolean interExist(int id) {
        for (Intern intern : enrolledInterns) {
            if (intern.getID() == id) {
                return true;
            }
        }
        return false;
    }
    
    public int addIntern(Intern intern) {
        if (!this.isActive || this.enrolledInterns.size() >= this.capacity) {
            System.out.println("Sorry !!!\nCourse is not active or at capacity");
            return -1;
        }
        if(interExist(intern.getID()) ){ //|| !intern.getExist() 
            System.out.println("Sorry !!!\nIntern already exists or does not exist");
            return -1;
        }
        intern.courses.add(this);
        this.enrolledInterns.add(intern);
        System.out.println("Intern is added successfully to the course");
        return this.capacity;
    }

    public static Course gtCourseById(int id ){
        for (Course course : Main.Courses) {
            if (course.getCourseId() == id) {
                return course;
            }
        }   
       System.out.println("Course does not exist");
       return null;
    }
    
}


