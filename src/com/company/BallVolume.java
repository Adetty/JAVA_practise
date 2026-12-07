import java.util.Scanner;

public class BallVolume {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius: ");
        double radius = sc.nextDouble();

        double volume = (4.0 / 3.0) * Math.PI * radius * radius * radius;
        System.out.println("Volume of ball = " + volume);
    }
}
