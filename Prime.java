public class Prime {
    public static void main(String[] args) {
       isPrime(7,2);
       

    }
    static void isPrime(int n,int i) {
      //Base case
      if(n<=1){
        System.out.println(n+" is not prime");
        return;
      }
      if(n%i==0){
        System.out.println(n+" is not prime");
        return;
      }
      if(i*i>n){
        System.out.println("Prime");
        return;
      }
     
      //Recursive case
      isPrime(n,i+1);
    }
  }


 