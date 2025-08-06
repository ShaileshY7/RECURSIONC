public class DecimalToBinary {
    public static void main(String[] args) {
        int ans=decimalToBinary2(20, 0,0);
        System.out.println(ans);
       // decimalToBinary(11, 0,0);
    }
    static void decimalToBinary(int n,int dec,int i) {
        if(n==0){
            System.out.print(dec);
            return;
        }
        decimalToBinary(n/2, dec+n%2*(int)Math.pow(10,i),i+1);
    }
    static int decimalToBinary2(int n,int dec,int i) {
         if(n==0){
            return dec;
         }
         return decimalToBinary2(n/2, dec+n%2*(int)Math.pow(10,i),i+1);
    }
}
