import java.util.Scanner;

public class EquilateralTriangleArea {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter arm (side length): ");
        double arm = sc.nextDouble();

        double area = (Math.sqrt(3) / 4.0) * arm * arm;
        System.out.println("Area of equilateral triangle = " + area);
    }
}
