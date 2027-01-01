import java.lang.reflect.Array;
import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner scan=new Scanner(System.in);

        float weight=scan.nextFloat();
        float height=scan.nextFloat();

        float BMI=weight/(height*height);

        if(BMI>25) System.out.println("Overweight");
        else if(BMI>18.5f) System.out.println("Normal weight");
        else System.out.println("Underweight");

    }
}