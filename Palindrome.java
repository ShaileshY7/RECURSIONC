public class Palindrome {
    public static void main(String[] args) {
        // boolean result=isPalindrome(151,151 ,0 );
        // System.out.println(result ?"Palindrome":"not");
        // int ans=palindrome(121);
        // if(ans==n){
        // System.out.println(ans);
        // }
    }
static boolean isPalindrome(int num,int org,int reverse){
         if(num==0){
            return org==reverse;
         }
         int digit=num%10;
          reverse=reverse*10+digit;
        return  isPalindrome(num/10, org, reverse);

    }
    static int palindrome(int n){
       return palindrome(n,0);
    }
    static int palindrome(int n,int rev){
        if(n==0){
            return rev;
        }
        return palindrome(n/10,rev*10+n%10);
    }
}
