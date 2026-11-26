package basics.loops;

public class nestedloop {

    public static void main(String[] args) {

        int x = 10;

        for (int i = 0; i < 2; i++) {

            for (int j = 0; j < 2; j++) {

                for (int k = 0; k < 5; k++) {

                    System.out.println("x=" + x);
                    x = x + 10;

                }
            }
        }

        System.out.println("The final value of x is " + x);
    }
}