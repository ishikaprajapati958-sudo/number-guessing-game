//You can define all the methods of an abstract class without inheritance

abstract class Abst
{
public abstract void abc();
public abstract void def();
public void hello()
{
System.out.println("hello");
}
}

public class useAbst
{
public void call()
{
Abst sb=new Abst(){
	public void abc()
	{
	System.out.println("I am in Abst");
	}
public void def()
	{
	System.out.println("I am in Abst");
	}
public void hello()
{
System.out.println("hello i am in anony");
}

};
sb.abc();
sb.def();
sb.hello();
}
public static void main(String [] ab)
{
useAbst u=new useAbst();
u.call();
}
}