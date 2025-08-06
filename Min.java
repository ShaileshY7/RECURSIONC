public class Min {
    public static void main(String[] args) {
        int [] arr = { 100, 20, 3, 40, 50 };
        int r=min(arr,0);
        System.out.println(r);
    }
    static int min(int a[],int index){
        if(index==a.length-1){
            return a[index];
        }
        int m=min(a,index+1);
        if(a[index]<m){
            m=a[index];
        }
        return m;
    }
}
