public class Task17{
public static void main(String[] args){

int number = 23489;
int count = 0;
 if(number == 0){

count = 1;
}else{


number = Math.abs(number);
while(number > 0){


number /= 10;
count++;



}


}

	System.out.print("the number as "+ count +" digit");

}

}