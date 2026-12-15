
package datastructures;

public class ArrayTest1 {

    public static void main(String[] args) {

        // Create an array with initial values
        int[] ages = {23, 233, 1, 23};
        System.out.println(ages.length);
        System.out.println(ages[0]);
        System.out.println(ages[1]);
        System.out.println(ages[2]);
        System.out.println(ages[3]);

        for (int i = 0; i < ages.length; i++) {
            System.out.println(ages[i]);
        }
    }
}
