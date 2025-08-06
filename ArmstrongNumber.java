public class ArmstrongNumber {
    public static void main(String[] args) {
        int n = 153;
        int digits=String.valueOf(n).length();
        isArmstrong(153,  0,n,digits);
    }
    static void isArmstrong(int n,int sum,int org,int digits) {
        if(n==0){
            if(sum==org){
            System.out.println("Armstrong Number");
           }
           else{
          System.out.println("Not Armstrong Number");
           }
        
            return;
        }
        int lastdigit=n%10;
        sum=sum+ (int) Math.pow(lastdigit, digits); 
        isArmstrong(n/10,sum,org,digits);
        

    }
}
