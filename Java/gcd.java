import java.util.Scanner;
public class gcd{
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter the no N1:");
    int N1= sc.nextInt();
    System.out.println("the no N1 is:"+N1);
    System.out.print("Enter the no N2:");
    int N2= sc.nextInt();
    System.out.print("the no N1 is:"+N2);
    int factor1,factor2;

    for(factor1=1;factor1<=N1;factor1++){
      if(factor1%N1==0){
        System.out.println(factor1);
      }
      break;
    }
     for(factor2=1;factor2<=N2;factor2++){
      if(factor2%N2==0){
        System.out.println(factor2);
      }
      break;
  }
  if(factor1==factor2){
    // int common =factor1;
    System.out.println("the common factor is"+factor1);
  }
  
}}