/**
 * Define a method that calculates the hypotenuse of a right triangle when
 * the lengths of side A and B are given.
 * @author davariusjavon
 */
public class HypotenuseApp {

    public static void main(String[] args) {

        double s1a = 3.0, s1b = 4.0;
        double s2a = 5.0, s2b = 12.0;
        double s3a = 8.0, s3b = 15.0;

        System.out.println("Side 1\tSide 2\tHypotenuse");

        System.out.println(s1a + "\t" + s1b + "\t" + hypotenuse(s1a, s1b));
        System.out.println(s2a + "\t" + s2b + "\t" + hypotenuse(s2a, s2b));
        System.out.println(s3a + "\t" + s3b + "\t" + hypotenuse(s3a, s3b));
    }

    public static double hypotenuse(double side1, double side2) {

        double square1 = Math.pow(side1, 2);
        double square2 = Math.pow(side2, 2);

        return Math.sqrt(square1 + square2);
        
        
    } // end method main
    
} // end class HypotenuseApp
