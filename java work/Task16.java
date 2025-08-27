public class Task16{
public static void main(String[] args){

String wich = "may Allah grant my wich";
 int count = 0;

String lowercase = wich.toLowerCase();

for(int i = 0; i < lowercase.length(); i++){
char choice = lowercase.charAt(i);
if (choice == 'a'|| choice == 'e'|| choice == 'i'|| choice == 'o'|| choice == 'u'){

count++;
}



}

	System.out.println("the vowel sound is "+ count);

}
}