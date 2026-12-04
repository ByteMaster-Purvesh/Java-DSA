package ArrayList;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ExArrayLsit {
    
    public static void main(String[] args) {

        //           Java Collection Fameworks  [List]

        /* 

        Java Collections Framework (JCF) is a unified architecture in the java.util package that provides ready-made interfaces, classes, and algorithms for storing and manipulating groups of objects efficiently. Unlike standard Java arrays, collections grow and shrink dynamically and come with built-in methods for searching, sorting, and data manipulation.


            Interface		
                1. List	
                
                2. Set 

                3. Queue/Deque

                4. Map


            Common Implementations
                1. ArrayList, LinkedList

                2. HashSet, LinkedHashSet, TreeSet

                3.PriorityQueue, ArrayDeque

                4. HashMap, LinkedHashMap, TreeMap


            Key Characteristics
                1. ArrayList offers fast random index access; LinkedList excels at frequent insertions and deletions.
                
                2. HashSet is fastest with no guaranteed order; LinkedHashSet keeps insertion order; TreeSet keeps elements sorted.

                3. PriorityQueue orders elements by priority; ArrayDeque is a fast double-ended queue for stack/queue operations.

                4. HashMap allows fast key lookups (unordered); LinkedHashMap preserves insertion order; TreeMap sorts entries by key.

        */

        /*
        
        1. List
        
        In Java, a List is an ordered collection (also called a sequence) that allows duplicate elements and provides index-based access. It is an interface in the java.util package and a core part of the Java Collections Framework.
        Unlike standard Java arrays, which have a fixed size, a List can dynamically grow and shrink as you add or remove elements.
        
        How to Implement -

        1. Collection framework is an Interface in Java.
        2. So, We can't create an Object from it become there is no Concreate Class.
            To Implement it 
        3. To create List there are some predifine class (Concreate classes). 
            ex,

                1. ArrayList.
                2. LinkedList.
                3. Stack.
                4. Vector.

        Let's start with ArrayLsit class.       
        
        */


        ArrayList<Integer> arr = new ArrayList<>();

        //        Inserting an elements by loops
         for (int i = 0; i < 6; i++) {
             arr.add(i);
         }

        // System.out.println(arr);

        // Method of manipulation of Lsit 

        //       1. add( element ) - Method is used to insert element at the top index into the List
        arr.add(12);
        arr.add(45);
        arr.add(5);
        arr.add(89);
        arr.add(27);

        //        System.out.print(arr);


        //        2. remove( element ) - Method is used to remove the element at the perticuler index from the List.
        System.out.print("\n\n Elements before deleting : ");

        System.out.print(arr);

        //        Remove one element by index
        System.out.print("\n\n Remove one element by index[0] : ");

        arr.remove(0);
        System.out.print(arr);


        //        Remove one element by Loop
        System.out.print("\n\n Remove one element by Loop (j < 2) : ");
        for(int j = 0 ; j < 2; j++){
            arr.remove(j);
        }
        System.out.print(arr);
    }
}
