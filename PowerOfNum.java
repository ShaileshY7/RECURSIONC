public class PowerOfNum {
    public static void main(String[] args) {
        int ans=power(2,5,1);
        System.out.println(ans);
    }
    static int power(int num,int pow, int sum) {
        if ( num> 0){
            return sum;
        }
       return power(num,pow,sum*(int)Math.pow(num,pow));

    }
}
