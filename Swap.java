//3 a.Wap to swap two numbers without using third variable with the use of local variable , instance variable and class variable
class SwapClass {
    static int a = 30;
    static int b = 40;

    static void swap() {
        System.out.println("Before Swap: a = " + a + ", b = " + b);

        // Swapping without third variable
        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println("After Swap: a = " + a + ", b = " + b);
    }

    public static void main(String[] args) {
        swap();
    }
}