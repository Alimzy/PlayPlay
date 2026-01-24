import java.util.Scanner;

public class Greeting{
public static void main(String[] args){
Scanner input = new Scanner(System.in);


System.out.print("Enter your name: ");
String name = input.nextLine();


if(name.equalsIgnoreCase("Alex")){

System.out.println("Hello Friend");

}else{

System.out.println("Hi Stranger");
}


}


}
