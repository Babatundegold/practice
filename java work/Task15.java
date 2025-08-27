public class Task15{
    public static void main(String[] args) {

  String uppercase = "SADIKU SK";
  char[] charArray = uppercase.toCharArray();

  for (int i = 0; i < charArray.length; i++) {
      if (charArray[i] >= 'A' && charArray[i] <= 'Z') {
       charArray[i] = (char) (charArray[i] + 32);
}
}
        
    String solution = new String(charArray);
    System.out.println("Lowercase: " + solution);

System.out.print("uppercase: " + uppercase);

}
}