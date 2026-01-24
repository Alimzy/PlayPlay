import java.util.Scanner;

public class NumberOfOccurence{
public static void main(String... args){

Scanner input = new Scanner(System.in);

System.out.println("Enter a letter: ");
String letter = input.nextLine();

//System.out.println("Enter character to check its number of occurrence: ");
//String character = input.nextLine();
//
System.out.println(checkNumberOfOccurrence(letter,'a'));

}

public static int checkNumberOfOccurrence(String word,char letter){

int counter = 0;
for(int count = 0; count < word.length();count++){
char separateLetter  = word.charAt(count);
if(separateLetter == letter){
counter++;
}
}
return counter;
}
}
