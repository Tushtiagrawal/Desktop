public class armstrong{
    public static void main(String[] args) {
        int num=125;
        armstrong1(num);
        // System.out.println("the armstrong num is: "+Fnum);
    }
    static void armstrong1(int num){
      int original=num;
      int armnumf=0;
      int armnum;
      while(num>0){
         armnum =num%10;
        armnum=armnum*armnum*armnum;
        armnumf +=armnum;
        num=num/10;
      }
      if(armnumf==original){
        System.out.println("the armstrong no is:"+armnumf);
      }
      else {
        System.out.println("the no. is not armstrong number");
      }
    }
}