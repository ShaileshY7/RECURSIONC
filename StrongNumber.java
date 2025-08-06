public class StrongNumber {
    public static void main(String[] args) {
        int n=145;
        int ans=strong(145);
        if(ans==n){
            System.out.println("Strong Number");
        }
        else{
            System.out.println("Not a Strong Number");
        }
    }
    static int strong(int n) {
          if(n==0){
            return 0;
          }
          return facto( n%10,0);
    }
    static int facto(int r,int sum) {
        if(r==1){
            return 1;
        }
        return sum+r*facto(r-1,sum);
    }
}
