class Laptop{
private String brand;
private String model;
private float price;

     Laptop(String brand ,String model,float price) {
        this.brand= brand;
        this.model = model;
        this.price = price;
    }

    public float apply_discount(float percentage){
        return this.price - (1-percentage/100)*this.price;

    }


}
public class Problem_05{
    public static void main(String[] args) {
        Laptop l = new Laptop("Dell", "A55Bew", 30000);
        System.out.println("New Price After Discount : "+ l.apply_discount(25));

    }
}