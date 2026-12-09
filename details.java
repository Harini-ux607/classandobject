import java.io.*;
import java.util.*;
class watch{
private String brand;
private int price;
private int warranty;
public void getdetails(){
Scanner s=new Scanner(System.in);
System.out.println("enter brand name:");
 brand=s.next();
System.out.println("enter price:");
price=s.nextInt();
System.out.println("enter warranty:");
warranty=s.nextInt();
}
public void displaydetails(){
System.out.println("brand:"+brand );
System.out.println("price:"+price );
System.out.println("warranty:"+warranty);
}
}
class details{
public static void main(String []args)
{
watch w1=new watch();
watch w2=new watch();
w1.getdetails();
w2.getdetails();
w1.displaydetails();
w2.displaydetails();
}
}

