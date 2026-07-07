class Rectangle{
    private float length ;
    private float width;
    Rectangle(float length , float width){
        this.length = length;
        this.width = width;
    }
    public float area(){
        return this.length * this.width;
    }
    public float perimeter(){
        return 2* (length + width);
    }
}
public class Problem_07{
    public static void main(String[] args) {
    Rectangle r = new Rectangle(5, 10);
    System.out.println("Rectangle Area = "+ r.area());
    System.out.println("Rectangle perimeter = "+ r.perimeter());
    }
}