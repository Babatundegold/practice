public class Task18{
public static void main(String[] args){

int number = 123456;
int sum = 0;

int temp = Math.abs(number);

while(temp > 0){

int digit = temp % 10;
sum += digit;
temp /=10;


}

System.out.println("the sum of digit in "+ number + " is: "+sum);

}
}