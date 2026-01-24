import java.util.Scanner;

public class PrimeNumber{
public static void main(String[] args){
Scanner input = new Scanner(System.in);


System.out.print("Enter a number: ");
int number = input.nextInt();

System.out.println(primeNumber(number));

}

public static String primeNumber(int number){
int factorial = 0;

for(int count = 1; count <= number; count++){

    if(number % count == 0){
        factorial++;
    }

}

if(factorial <= 2){

return "This is a prime number";
}


return "This is not a prime number";
}
}
