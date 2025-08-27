public class Task20{
public static void main(String[] args){

int number = 123456;
int smallestDigit = 0;

int tempNumber = Math.abs(number);
if(tempNumber == 0){

smallestDigit = 0;

}else{

while(tempNumber > 0){

int digit = tempNumber % 10;
if (digit < smallestDigit){

smallestDigit = digit;

}

tempNumber /= 10;

}


}


System.out.print("smallest digit of "+ number +" is "+ smallestDigit);

}
}