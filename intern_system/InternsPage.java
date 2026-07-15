package intern_system;
import java.util.Scanner;
public class InternsPage {
    public static void mainPage(){
        Scanner scn = new Scanner(System.in);
        System.out.println("1.Enroll to Course\n2.Show Intern Courses\n3.Exit");
        int choice = scn.nextInt();
        switch (choice) {
            case 1 :
                System.out.println("Enter intern ID");
                int id = scn.nextInt();

                Intern i = Intern.getIntern(id);
                System.out.println("Enter Course ID");
                int cid = scn.nextInt();
                Course c = Course.CourseExist(cid);
                System.out.println(c.addIntern(i));
                break;
            case 2 :
                System.out.println ("Enter intern ID");
                int internID = scn.nextInt();
                Intern intern = Intern.getIntern(internID);
                intern.getCourses();
                break;
            case 3 :
                break;
            default:
                throw new AssertionError("Invalid input");
        }
        Main.homePage();
    }
}
