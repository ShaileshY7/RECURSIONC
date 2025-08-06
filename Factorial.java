public class Factorial {
    public static void main(String[] args) {
        //fact(5,1);
       int r=fact(5);
       System.out.println(r);
    }
    static void fact(int n,int result){
        if(n==1){
            System.out.println("Fact is "+result);
            return;
        }
        fact(n-1, result*n);

    }
    static int fact(int n){
        if(n==1){
            return 1;

        }
        return n*fact(n-1);
    }

}
