import java.util.Scanner;

public class MathPow{
public static void main(String... args){
Scanner input = new Scanner(System.in);

System.out.println("Enter a number: ");
int number = input.nextInt();

System.out.println("Enter a power of number: ");
int powerOf = input.nextInt();

System.out.println(mathPowFunction(number,powerOf));

}

public static int mathPowFunction(int number,int powerOf){

int finalResult = 1;
for(int count = 1; count <= powerOf;count++){
finalResult *= number;

}
return finalResult;
}
}
