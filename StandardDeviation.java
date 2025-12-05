import java.util.Arrays;

public class StandardDeviation{
public static void main(String[] args){


int[] myNumbers = {1,2,3,4,5};
System.out.println(sumOfNumbers(myNumbers));
System.out.println(lengthOfArray(myNumbers));
System.out.println(meanOfNumbers(myNumbers));
System.out.println(Arrays.toString(isDeviation(myNumbers)));
System.out.println(Arrays.toString(isDeviationSquare(myNumbers)));
System.out.println(sumOfDeviation(myNumbers));

}

public static int sumOfNumbers(int[] myNumber){

int sum = 0;
 for(int count = 0;count < myNumber.length; count++){
sum = sum + myNumber[count];


}

return sum;
}

public static int lengthOfArray(int[] myNumber){

int length = myNumber.length;

return length;
}

public static double meanOfNumbers(int[] myNumber){

double sumOfNumbers = sumOfNumbers(myNumber);
double lengthOfNumbers = lengthOfArray(myNumber);

double mean = sumOfNumbers / lengthOfNumbers;
return  mean;
}

public static double[] isDeviation(int[] myNumber){
int sum = 0;
double mean = meanOfNumbers(myNumber);
double[] deviation = new double[myNumber.length];
for(int count = 0; count < myNumber.length; count++){
 deviation[count] = myNumber[count] - mean;


}
return deviation;

}

public static double[] isDeviationSquare(int[] myNumber){
double[] deviationSquare = new double [myNumber.length];

double[] deviation = isDeviation(myNumber);

for(int count = 0; count < myNumber.length; count++){
deviationSquare[count] = deviation[count] *  deviation[count]; 


}

return deviationSquare;
}

public static double sumOfDeviation(int[] myNumber){
double sum = 0;

for(int count = 0; count < myNumber.length;count++){

sum += myNumber[count];

}
return sum;

}


}
