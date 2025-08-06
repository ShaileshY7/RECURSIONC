public class SumOfDigit {
    public static void main(String[] args) {
      // sumOfDigit(734676734,0);
       int ans=sumOfDigit(4563);
       System.out.println("Sum of digit is "+ ans);
    }
    //Through void
    static void sumOfDigit(int n,int sum) {
        //Base case
        if(n==0) {
            System.out.println(sum);
            return;
        }
        sumOfDigit(n/10, sum+n%10);
    }
    //Through  return type int
    static int sumOfDigit(int n) {
           return SumOfDigits(n, 0);
    }
    //Helper function
    static int SumOfDigits(int n,int sum) {
        //Base case
        if(n==0) {
            return sum;
        }
        return SumOfDigits(n/10, sum+n%10);

    }
}
