import java.util.Scanner;

public class Greeting{
public static void main(String[] args){
Scanner input = new Scanner(System.in);


System.out.print("Enter pet choice: ");
String pet = input.nextLine();


if(pet.equalsIgnoreCase("dog")){

System.out.println("Woof! Dogs are awesome! ");

}else{

System.out.println("Cool choice but i love dogs");
}




}


}
