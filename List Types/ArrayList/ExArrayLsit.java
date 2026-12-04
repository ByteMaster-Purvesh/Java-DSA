package ArrayList;

import java.util.ArrayList;
import java.util.Collection;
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


        //  Ways of Initiation & Declaration of List
        ArrayList<Integer> arr = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        Collection<Integer> coltn = new ArrayList<>();


        //  Method of manipulation of List


        //  1. add( element ) :
        //  - Method is used to insert element at the top index into the List
        //  - Inserting some element by add( element) method one by one.

        arr.add(12);
        arr.add(45);
        arr.add(5);
        arr.add(89);
        arr.add(27);

        System.out.print("\n\n Inserting some element by add( element) method one by one. - "+ arr);

        //  - Inserting some element by add( element ) method using loop

        for (int i = 0; i < 6; i++) {
            arr.add(i);
        }

        System.out.print("\n\n Inserting some element by add( element) method using loop - "+ arr);


        //  2. remove( element ) :
        //  - Method is used to remove the element from the particular index in the List.
        //  - Remove one element by index

        arr.remove(0);

        System.out.print("\n\n Remove one element by first index[0] position : "+ arr);

        //  Remove one element by remove( element ) method using Loop

        for (int j = 0 ; j < 2; j++){
            arr.remove(0);
        }
        System.out.print("\n\n Removed one element upto first index[j < 2] by Loop  : "+ arr);

        //  3. addAll( element ) :
        //  - Method is used to add all element into list at once.
        //  - Adding all element.

        list.addAll(arr);
        coltn.addAll(list);
        System.out.print("\n \n Adding all element of array_1 into list_1 : "+ list);
        System.out.print("\n \n Adding all element of array_1 into collection_1 : "+ coltn);


        //  4. removeall() -
        //  - Method is used to remove all element of the list at once.
        //  - Let's remove all of the elements from the Collection class

        coltn.removeAll(list);

        System.out.print("\n\n Removed all of the elements from the Collection list : "+ coltn);

        //  5.isEmpty( element ) :
        //  - Method is used to check weather the list is empty or not.
        //  - Let's use it to check the collection, array list is empty or contain any element.

        System.out.print("\n\n Finding, Is that Collection list is empty. : "+ coltn.isEmpty());
        System.out.print("\n\n Finding, Is that Array list is empty. : "+ arr.isEmpty());

        //  6. sort() -
        //  - Method is used to sort the elements of list by assenting order.

        //  System.out.print("/n/n Method is used to sort the elements of list by assenting order."+ arr.sort());
    }
}
