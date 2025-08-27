public class Task19{
public static void main(String[] args){

int number = 123456;
int lagestDigit = 0;

int tempNumber = Math.abs(number);
if(tempNumber == 0){

lagestDigit = 0;

}else{

while(tempNumber > 0){

int digit = tempNumber % 10;
if (digit > lagestDigit){

lagestDigit = digit;

}

tempNumber /= 10;

}


}


	System.out.print("lagest digit of "+ number +" is "+ lagestDigit);

}
}