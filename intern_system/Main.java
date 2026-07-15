package intern_system;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class Main {
    public static List<Intern> interns = new ArrayList<>();
    public static List<Course> Courses = new ArrayList<>();
    public static Scanner scn = new Scanner(System.in);
    public static void homePage (){
        System.out.println("Welcome to the Intern Management System");
        System.out.println("=======================================");
        System.out.println("1.Courses\n 2.Interns\n 3.Exit");
        int choice = scn.nextInt();
        switch (choice) {
            case 1:
                CoursePage.mainPage();
                break;
            case 2:
                InternsPage.mainPage();
                break;
            case 3:
                break;
            default:
                throw new AssertionError("Invalid input\n");
        }

    }
    public static void main(String[] args) {
        
       
        Course course1 = new Course(1, 1);
        Course course2 = new Course(2, 5);
        Course course3 = new Course(3, 4);
        Courses.add(course1);
        Courses.add(course2);
        Courses.add(course3);

        Intern intern1 = new Intern(101, "intern1@example.com");
        Intern intern2 = new Intern(102, "intern2@example.com");
        Intern intern3 = new Intern(103, "intern3@example.com");
        interns.add(intern1);
        interns.add(intern2);
        interns.add(intern3);
         homePage();
    
        
    }
}