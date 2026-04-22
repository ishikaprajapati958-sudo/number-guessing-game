// Wap to swap two numbers without using third variable with the use of local variable , instance variable and 
//class variable
class Swap1 {
    int a=10,b=20;  //instance variable
    public static void main(String[] args) {

        Swap obj = new Swap();
    
        System.out.println("before swap a=" +obj.a);
        System.out.println("before swap b=" +obj.b);

        obj.a= obj.a+obj.b;
        obj.b= obj.a-obj.b;
        obj.a= obj.a-obj.b;

        System.out.println("after swap-i a=" +obj.a);
        System.out.println("after swap-i b=" +obj.b);

    }
}