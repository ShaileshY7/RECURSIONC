public class BinToDec {
    public static void main(String[] args) {
     int ans=  binaryToDecimal(100001, 1, 0);
     System.out.println("Decimal number is:" +ans);
      // binaryToDecimal1(1000, 1, 0);
    }
    static int binaryToDecimal(int n,int i ,int dec) {
        //Base case
        if (n==0) {
           return dec;
        }
        return binaryToDecimal(n / 10, i+1, dec + (int)Math.pow(2,i-1)*(n % 10));
    }

    //through void
    static void binaryToDecimal1(int n,int i ,int dec) {
        //Base case
        if (n==0) {
            System.out.println("Decimal number is:" +dec);
            return;
        }
        binaryToDecimal1(n/10, i+1, dec+(int)Math.pow(2, i-1)*(n%10));
    }

}
