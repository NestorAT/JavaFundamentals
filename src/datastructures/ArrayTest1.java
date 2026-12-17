 package datastructures;

public class ArrayTest1{
    public static void main(String[] args){
        //Create an array of integer numbers with capacity of 2000
        int[] numbers = new int[2000];
        String[] names = new String[2000];
        int[] ages = {23, 233, 1, 23};
        System.out.println(ages.length);
        System.out.println(ages[0]);
        System.out.println(ages[1]);
        System.out.println(ages[2]);
        System.out.println(ages[3]);
        for (int i = 0; i < ages.length; i++) {
            System.out.println(ages[i]);
        }

        int i = 0;
        System.out.println(ages[i]);  
        i = i + 1;
        System.out.println(ages[i]);  
        i = i + 1;
        System.out.println(ages[i]);  
        i = i + 1;
        System.out.println(ages[i]);  
    }
}