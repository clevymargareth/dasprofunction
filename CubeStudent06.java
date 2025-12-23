import java.util.Scanner;

public class CubeStudent06 {
    
    static int calculateArea(int side) {
        return 6 * side * side;
    }
    static int calculateVolume(int side) {
        return side * side * side;
    }

    public static void main(String[] args) {
        int side = 5; 

        System.out.println("Side of cube = " + side);
        System.out.println("Surface Area = " + calculateArea(side));
        System.out.println("Volume = " + calculateVolume(side));
    }
}


