public class NamePrint{
    public static void main(String[] args) {
        show(5);
    }
    static void show(int n){
       if(n==0){
        return;
       }
        System.out.println("Shailesh "+ n);
        show(n-1);
        System.out.println("Yadav "+ n);

    }
}