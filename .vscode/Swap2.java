// Wap to swap two numbers without using third variable with the use of local variable , instance variable and 
//class variable
class Swap2 {
    static int a=10,b=20;  //class variable
    public static void main(String[] args) {

        System.out.println("before swap a=" +Swap2.a);
        System.out.println("before swap b=" +Swap2.b);

        Swap2.a= Swap2.a+Swap2.b;
        Swap2.b= Swap2.a-Swap2.b;
        Swap2.a= Swap2.a-Swap2.b;

        System.out.println("after swap-s a=" +Swap2.a);
        System.out.println("after swap-s b=" +Swap2.b);

    }
}