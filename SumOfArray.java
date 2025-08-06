public class SumOfArray {
    public static void main(String[] args) {
        int arr[]={10,20,30,40,50};
        int ans=doSum(arr, 0);
        System.out.println(ans);
    }
    static int doSum(int[] a,int index) {
        // if(index == a.length-1) {
        //     return a[index];
        // }
        // int sum=doSum(a, index+1);
        // return sum+a[index];
        if(index==a.length){
            return 0;
        }
        int sum=doSum(a, index+1);
        return sum+a[index];
        
    }
}
