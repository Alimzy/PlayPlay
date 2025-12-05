import java.util.Arrays;

public class oddArray{
public static void main(String[] args){

int[] myNumbers = {0,5,3,2,4,5,0};
System.out.println(Arrays.toString(clueless(myNumbers)));
System.out.println(Arrays.toString(highestLowest(myNumbers)));
System.out.println(difference(myNumbers));
}

public static int[] clueless(int[] myNumber ){

int[] newArray = new int[myNumber.length];
for(int count = 0; count < myNumber.length; count++){
if(myNumber[count] % 2 == 0){
newArray[count] = myNumber[count] * 2;
}else if(myNumber[count] % 2 != 0){
newArray[count] = myNumber[count] + 1;
}else{
newArray[count] = myNumber[count] - 1;

}


}
return newArray;
}

public static int[] highestLowest(int[] myNumber){
int[] newArray = new int[2];
int largest = myNumber[0];
int smallest = myNumber[0];

for(int counter = 0; counter < myNumber.length;counter++){
if(myNumber[counter] >= largest){
largest = myNumber[counter];
newArray[0] = counter;
}
if(myNumber[counter] <= smallest){
smallest = myNumber[counter];
newArray[1]= counter;

}
}
return newArray;
}
public static int difference(int[] myNumber){
int largest = myNumber[0];
int smallest = myNumber[0];

for(int number:myNumber){
if(number > largest){
largest = number;
}
if(number < smallest){
smallest = number;
}


}
int division = largest - smallest;

return division;
}

}
