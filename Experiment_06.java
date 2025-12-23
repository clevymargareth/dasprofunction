import java.util.Scanner;

public class Experiment_06 {
     public static void main(String[] args) {
        
        Scanner input = new Scanner (System.in);
        int p, l, t, L, vol;
        System.out.print("Input length = ");
        p = input.nextInt();
        System.out.print("Input width = ");
        l = input.nextInt();
        System.out.println("Input height = ");
        t = input.nextInt();

        L = p*l;
        System.out.println("Area of the rectangle = " + L);
        vol = p*l*t;
        System.out.println("Volume of the rectangle = "+vol);

    }
        static int calculateArea (int l, int w, int h) {
            int vol = calculateArea(l, w)*h;
            return vol;
        }
        static int calculateArea (int l, int w) {
            int area = l*w;
            return area;
        }

    public class Experiment_06version2{
        
        public static void main(String[] args) {
            Scanner input = new Scanner (System.in);
            int p, l , t, L, vol;
            System.out.print("Input length = ");
            p = input.nextInt();
            System.out.println("Input width = ");
            l = input.nextInt();
            System.out.println("Input height = ");
            t = input.nextInt();

            L = calculateArea(p, l);
            System.out.println("Area of the rectangle = " + L);
            vol = calculateArea(t, p, l);
            System.out.println("Volume of the rectangle = "+vol);

        }   
}
}
