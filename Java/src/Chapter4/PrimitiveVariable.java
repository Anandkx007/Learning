package Chapter4;

public class PrimitiveVariable {

    /**
     *
     * * What is a variable ?
     *
     *   It is a container which holds a value.
     *
     *   How to declare ?
     *
     *   Datatype Variable Name = value ;
     *
     *  Java is Static typed language i.ee we mandatory have do define the datatype
     *  of a variable
     *
     *  Java is a Strongly Typed Language i.e there is a restriction on what
     *  value can be assigned to a variable.
     *
     *  => Variable Naming Convention :- -
     * Variable name is case sensitive.
     * -Variable name can be any legal identifier means can contain Unicode letters & Digits. -
     * Variable name can start with $ , - (underscore) and letter
     * Variable name cannot be Java reserved Keyword like "new", "class" , "While", "for", "interface" , "int", "float" etc. -
     * Variable Should be small if it contains only 1 word also camel case should be followed. -
     * For constant variable name should be defined in Capital Letters
     *
     */


    /**
     *      Primitive Type ->  char(2bytes), byte(1byte), short(2bytes), int(4bytes), long(8bytes), float(4bytes), double(8bytes), boolean(1bit)
     *
     *         Kind Of PrimitiveVariable :-
     * * Member / Instance Variable
     * -
     * It is a variable of the class i.e is created when an object of the
     * class containing it is created.So, each object of the class has
     * its individual copy of member variable.
     *
     * * Local Variable
     * These variables are the variables that are defined inside a method. of the method finishes , it gets destroyed.
     *
     * * Static/Class Variable
     * Only one copy of static / class variable exists. All objects can access it using class name .
     *
     * * Method Parameters -
     * -These are the variables that are passed to a method.
     * * Constructor Parameters
     * -These are the variables that are passed to a constructor
     *
     * | **Primitive Type** | **Size**          | **Range**                                                                  | **Default Value** |
     * | ------------------ | ----------------- | -------------------------------------------------------------------------- | ----------------- |
     * | `byte`             | 1 byte (8 bits)   | -128 to 127                                                                | 0                 |
     * | `short`            | 2 bytes (16 bits) | -32,768 to 32,767                                                          | 0                 |
     * | `int`              | 4 bytes (32 bits) | -2,147,483,648 to 2,147,483,647                                            | 0                 |
     * | `long`             | 8 bytes (64 bits) | -9,223,372,036,854,775,808 to 9,223,372,036,854,775,807                    | 0L                |
     * | `float`            | 4 bytes (32 bits) | \~±3.40282347E+38F (6-7 decimal digits precision)                          | 0.0f              |
     * | `double`           | 8 bytes (64 bits) | \~±1.79769313486231570E+308 (15 decimal digits precision)                  | 0.0d              |
     * | `char`             | 2 bytes (16 bits) | 0 to 65,535 (Unicode characters)                                           | '\u0000'          |
     * | `boolean`          | **JVM dependent** | `true` or `false` (No exact size specified; JVM may use 1 byte internally) | false             |
     *
     */
}
