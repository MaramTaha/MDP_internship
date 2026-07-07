class Car {
    private String make;
    private String model;
    private int year;

    public Car(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }
    public int  age(int current_year) {
        return current_year - this.year;
    }

}
public class Problem_09{
    public static void main(String[] args) {
    Car c = new Car ("Nissan","Sintra",2017);
    System.out.println("Car Age = " + c.age(2026));
    }
}