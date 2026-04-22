//WAP to define a class describe its constructor, overload the constructor and instantiate its object.
class ConstructorChaining {

    // Default constructor
    ConstructorChaining() {
        this(10);   
        System.out.println("Default Constructor");
    }

    ConstructorChaining(int x) {
        this(10, 20);  
        System.out.println("Constructor with one parameter: " + x);
    }

    ConstructorChaining(int x, int y) {
        System.out.println("Constructor with two parameters: " + x + ", " + y);
    }

    public static void main(String[] args) {
        ConstructorChaining obj = new ConstructorChaining();
    }
}