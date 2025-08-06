public class EvenOdd {
    static void countEvenOdd(int n,int even,int odd){
        if(n==0){
            System.out.println("even "+even+" odd "+odd);
            return;
        }
         
        // if(n%2==0){
        //     countEvenOdd(n-1, even+1, odd);
        // }
        // else{
        //     countEvenOdd(n-1, even, odd+1);
        // }
        if(n%2==0){
            even++;
        }
        else{
            odd++;
        }
        countEvenOdd(n-1, even, odd);
    }
    static int[] countEvenOdd(int n){
       if(n==0){
        int arr []=new int[2];
        return arr;
       }
       int arr[]=countEvenOdd(n-1);
       if(n%2==0){
        arr[0]++;
       }
       else{
        arr[1]++;
       }
       return arr;
        
    }

    
    public static void main(String[] args) {
       // countEvenOdd(100,0 ,0);
      int [] ans= countEvenOdd(100);
      System.out.println("even "+ans[0]+" odd "+ans[1]);
    }
}
