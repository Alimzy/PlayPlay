import java.util.Scanner;

public class LengthOfString{
public static void main(String... args){
Scanner input = new Scanner(System.in);

System.out.println("Enter a letter: ");
String letter = input.nextLine();


System.out.println(lengthOfString(letter));

}

public static int lengthOfString(String letter){

int counter = 0;

for(int count = 1; count <= letter.length();count++){
counter ++;

}


return counter;
}
}
