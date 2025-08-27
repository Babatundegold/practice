public class Task14{
public static void main(String[] args){

String lowercase = "mr oluwaphemmy";
String uppercase = lowercase.toUpperCase(); 

char[] Uppercase = lowercase.toCharArray();

for (int i = 0; i < Uppercase.length; i++){
    if(Uppercase[i] >= 'a' && Uppercase[i] <= 'z'){
        Uppercase[i] = (char) (Uppercase[i] - 32);
    }
}
String solution = new String(Uppercase);
System.out.print("Upper case:"+ solution);

}
}