package intern_system;
import java.util.Scanner;

public class CoursePage {
    public static void mainPage(){
         Scanner scn = new Scanner(System.in);
        System.out.println("1. Add New Course\n2. Show All Courses\n3.Exit");
        int choice = scn.nextInt();
        switch (choice) {
            case 1 :
                System.out.println("Enter Course ID ");
                int cid = scn.nextInt();
                System.out.println("Enter Course Capacity");
                int cap = scn.nextInt();
                Course c = new Course(cid, cap);
                Main.Courses.add(c);
                System.out.println("Course is added successfully");

                break;
            case 2 :
                System.out.println("All Courses");
                if (Main.Courses.isEmpty()) {
                    System.out.println("No courses available.");
                } else {
                    for (Course course : Main.Courses) {
                        System.out.println("Course ID: " + course.getCourseId() + ", Capacity: " + course.getCapacity());
                    }
                }
                break;
            case 3 :
                break ;
            default:
                throw new AssertionError("Invalid input");
        }
        Main.homePage();
    }
}

