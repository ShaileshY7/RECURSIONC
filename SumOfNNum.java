public class SumOfNNum{
      public static void main(String[] args) {
            // int ans=sumOfN(100,0,1);
            // System.out.println(ans);
            sum(5,0,1);
      }
      static int sumOfN(int n,int sum,int start) {
             //Base case
                if(start>n){
                    return sum;
                }
                return sumOfN(n,sum+start,start+1);
      }
      //through void
      static void sum(int n,int sum,int start) {
        //Base case
        if(start>n){
            System.out.println(sum);
            return;
        }
        sum(n,sum+start,start+1);
      }
}
