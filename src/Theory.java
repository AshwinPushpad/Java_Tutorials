public class Theory {
    public static void main(String[] args) {

    }

    public static void dataTypes(){
    /*
    Data Types
    * Primitive Types: stores actual values
    * Reference Types: store addr of the obj they refer to

    decimal points
    */
        byte b = 1;

        short s = 2;
        int i = 3;
//        all integer literals are int by default.
        long l = 4_0000_0000_0000_0000L;
//        we can use `_` to improve readability
//        we need to use L/l to imply long datatype

        char c = 'a';
//        characters are annotated with single quotes

        double d = 4.0;
//        you cant convert double to float, since it requires more memory allocation
        float f = 1.1f;
//        floating point numbers are double by default, hence needs F/f at end.
        var v = 1;
//        var is like ditto datatype which takes datatype of whatever it holds for the first
//        time like int in this case, since java is static strict typed it cant change later on.
    }

    public static void typeConversions(){

        short s = 3;
        int i3 = s;
//        smaller types can go in bigger ones but not vice versa.
//        cant do `s = i3`, since s have 2 byte memory allocated and i3 want 4 to be stored

        double d8 = i3;
        d8 = 8_0000_0000_0000L;
//        double can hold 4-byte int as well as 8-byte long

        char c = 100;
//        `c` will have value = `d`




    }

}