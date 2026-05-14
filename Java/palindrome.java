
import java.util.Scanner;
public class palindrome{
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in) ;
      int num,revnum=0;
     
      int i,orginum=0;
      System.out.println("Enter the 3 digit number");
      num=sc.nextInt();
      System.out.println("the number is"+num);
     orginum=num;
      
      for(i=0;i<3;i++){
        int r= num%10;
        revnum=revnum*10 +r;
        num=num/10;
      }
      if(revnum==orginum)
      System.out.println("the number is palindrom");
      else
      System.out.println("the number is not palindrom");
      
    }
}