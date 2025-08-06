package Chapter5;

import java.util.Arrays;

public class NonPrimitiveVariable {

    /**
     *
     *   => Reference Data Types (Non-Primitive Date Types)
     *
        There are mainly 4 types of non primitive data types
     *
     *      - Class
     *      - String
     *      - Interface
     *      - Array
     *
     *
     *          ------------- Class ---------------
     *   * What is reference ?
     *
     *
     *  1.  new keyword allocates a memory block object and the variable's name holds a reference to actual memory.
     *
     *  2.  In Java , everything is pass by value. So with the help of reference variables we're achieving the
     *  functionality of pointers in CPP
     *
     *       -------------- String ----------------
     *
     *  1. Strings are immutable in Java
     *  2. it contains String literal.
     *  3. Inside heap , there is a fixed memory Space Called String Constant Pool So the String variable holds a
     *  reference of corresponding string literal in String Constant Pool.
     *
     *  Since strings are immutable ,2 same strings holds reference to same string literal in String Constant
     *  Pool So both s1 & s2 holds reference to same string literal "hello". This applies for normal strings.
     *
     *  If we create using new keyword
     *  it'll be stored as normal object in heap;
     *  String B = new String ("hello");
     *
     *      -------------- Interface ----------------
     *
     *  So we can store the objects of a child in a parent one or we can store the objects in same class itself
     *  but we cannot create an object of interface .
     *
     *
     *      ---------------- Array -------------
     *  Sequence of memory storing same datatype.
     *
     *  Arrays can be assigned in multiple ways It can be of multiple types like 1D , 2D etc.
     *
     *
     *
     Why the need for wrapper classes ? -> We get the advantages of passing by reference.
     For example
     if we've declared a wrapper type of int i. e Integer type, we can change it later on it'll change in
     memory as well because in wrapper we're storing reference. In primitive this won't be possible as they're
     stored in stack not in heap.
     *
     *
     */

    static int [] arr = new int[5];
    static int [] arr2 = new int[5];

    static int [][] arr3 = new int [3][4];

    // all the value will be default 0

    public static void main(String[] args) {
        System.out.println(arr3[0].length);
        Integer a = 100;
        Integer b = a;
        a = 200;
        System.out.println(b == a); // Still prints 100, because Integer is immutable and a new object was created


        int ai = 100;
        int bi = ai;
        ai = 200;
        System.out.println(bi==ai); // Prints 100 — just a value copy

    }


}
