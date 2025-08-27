public class Task13{
public static void main(String[] arg){

String fruit = "apple and egg";
int count = 0;
	for (int i = 0; i < fruit.length(); i++){
if(fruit.charAt(i) == 'e'){

count++;
}
}
	
	System.out.println("The number of e in fruit is "+ count);

}
}