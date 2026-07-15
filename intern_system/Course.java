package intern_system;
import java.util.ArrayList;
import java.util.List;
public class Course {
    private int courseId;
    private int capacity;
    private List <Intern>enrolledInterns = new ArrayList<>();
    private int enrolledCount ;
    private boolean isActive ;

    public Course(int courseId, int capacity) {
        this.courseId = courseId;
        this.capacity = capacity;
        this.enrolledCount = 0;
        this.isActive = true;
    }

    public int getCourseId() {
        return courseId;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int newCapacity) {
        if (newCapacity < enrolledCount) {
            throw new IllegalArgumentException("newCapacity < enrolled count");
        }
        this.capacity = newCapacity;
        this.enrolledInterns = new ArrayList<>(newCapacity);
    }

    public List<Intern> getInterns() {
        return new ArrayList<>(enrolledInterns);
    }
    
    public boolean interExist(int id) {
        for (Intern intern : enrolledInterns) {
            if (intern.getID() == id) {
                return true;
            }
        }
        return false;
    }
    
    public int addIntern(Intern i) {
        if (!this.isActive || this.enrolledCount >= this.capacity) {
            throw new IllegalStateException("Sorry !!!\nCourse is not active or at capacity");
            
        }
        if(interExist(i.getID()) || !i.getExist()){  
            throw new IllegalArgumentException("Sorry !!!\nIntern already exists or does not exist");
        }
        i.courses.add(this);
        this.enrolledInterns.add(i);
        this.enrolledCount++;
        System.out.println("Intern is added successfully to the course");
        return this.capacity;
    }

    public static Course CourseExist(int id ){
        for (Course course : Main.Courses) {
            if (course.getCourseId() == id) {
                return course;
            }
        }   
       throw new IllegalArgumentException("Course does not exist");
    }
    
}


