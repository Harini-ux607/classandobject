import java.io.*;
import java.util.*;
class note{
private String name;
private int price;
private int totalpage;
public void displaydetails(){
Scanner s=new Scanner(System.in);
System.out.println("enter name:");
name=s.nextLine();
System.out.println("enter price:");
price=s.nextInt();
System.out.println("totalpage:");
totalpage=s.nextInt();
}
public void getdetails(){
System.out.println("name:"+name);
System.out.println("price:"+price);
System.out.println("totalpage:"+totalpage);
}
}
class book{
public static void main(String[] args){
note n1=new note();
note n2=new note();
n1.displaydetails();
n2.displaydetails();
n1.getdetails();
n2.getdetails();
}
}