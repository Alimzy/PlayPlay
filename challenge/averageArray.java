import java.util.Scanner;

public class averageArray{
public static void main(String... args){
Scanner input = new Scanner(System.in);


double[] myArray = {4, 5, 7, 5};

System.out.println(average(myArray));

}

public static int average(int[] myArray){

int sum = 0;

for(int count = 0; count < myArray.length;count++){
sum += myArray[count];

}

int average = sum / myArray.length;
return average;
}

public static double average(double[] myArray){

int sum = 0;

for(int count = 0; count < myArray.length;count++){
sum += myArray[count];

}

double average = sum / myArray.length;
return average;
}



}
