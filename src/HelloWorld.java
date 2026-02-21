public class HelloWorld {
// class name should be same as file name

    public static void main(String[] args) {
    // main: entry point, method must be in a java program
    // public: class access specifier
    // static: cant change
    // void: return type
    // String[] args: parameters (array of Strings)

        System.out.println("Hello World");
    }
}

/*
.java : Plain UTF-8 text
.class : Bytecode(~assembly)
----------

fn.java --exec with `javac fn.java` --> fn.class
fn.class --exec with `java fn` --> program result
----------

fn.class -- inspect with `javap -c fn.class` -->
 */

