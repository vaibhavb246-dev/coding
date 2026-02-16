package day33String;


import java.util.ArrayList;
import java.util.Collections;

public class CollectionMethods {



    public static void main(String[] args) {

        ArrayList<Integer> al = new ArrayList<>();

        al.add(100);
        al.add(50);
        al.add(150);
        al.add(25);
        al.add(75);
        al.add(125);
        al.add(175);

        System.out.println("Original List: " + al);

        // MUST sort before binarySearch
        Collections.sort(al);
        System.out.println("Sorted List: " + al);

        System.out.println("Index of 75: " + Collections.binarySearch(al, 75));
        System.out.println("Index of 175: " + Collections.binarySearch(al, 175));

        Collections.rotate(al, 2);
        System.out.println("After Rotate: " + al);
        
    }
}


