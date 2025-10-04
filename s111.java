interface Operation {
    double PI = 3.142;  
    double volume();
}

class Cylinder implements Operation {
    double radius, height;

    Cylinder(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    public double volume() {
        return PI * radius * radius * height;
    }
}
public class s111{
    public static void main(String[] args) {
        Cylinder c = new Cylinder(7, 10); 
        System.out.println("Volume of Cylinder: " + c.volume());
    }
}
