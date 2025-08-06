public class EvenAndOddDigit {
    public static void main(String[] args) {
       evenAndOdd(647848934, 0, 0, 0);
    
    }
    static void evenAndOdd(int n,int even,int odd,int ld) {
        if(n==0) {
            System.out.println("Even digits: "+even +" Odd digits: "+odd);
            return;
        }
        if(ld%2==0){
           even++;
        }
        else{
           odd++;
        }
        evenAndOdd(n/10, even, odd, n%10);
        
    }
  
}
