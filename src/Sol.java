import java.util.Scanner;

public class Sol {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        int a = sc.nextInt();
        int b = sc.nextInt();

        Add adder = new Add();
        Multiplier multiplier = new Multiplier();

        int sum = adder.add(a, b);
        System.out.println("Sum = " + sum);

        int product = multiplier.multiply(a, b, adder);
        System.out.println("Product = " + product);
    }

}

abstract class Calculator {
    abstract int add(int a, int b); 
}

class Add extends Calculator {
    @Override
    int add(int a, int b) {
        System.out.println("Adding no: " + a + " " + b);
        return a + b;
    }
}

class Multiplier {
    int multiply(int a, int b, Calculator cal) {
        int result = 0;

        for (int i = 0; i < b; i++) {
            result = cal.add(result, a);
        }

        return result;
    }
}
    