public class CountZeroes {
    public static void main(String[] args) {
         int ans=countZeroes(450550560, 0);
         System.out.println(ans);
    }
    static int countZeroes(int n,int count) {
        //Base case
         if(n==0){
            return count;
         }
         if(n%10==0){
            count++;
         }
        return countZeroes(n/10,count);
    }
}    
