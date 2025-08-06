public class Sorted {
    public static void main(String[] args) {
        int arr[]={10,20,130,40};
        System.out.println(isSorted(arr, 0)
        ? "Sorted":"Not sorted");
    }
    static boolean isSorted(int[] arr,int index) {
        // if(index==arr.length-1) {
        //    return true;
        // }
        // return arr[index]<arr[index+1] && isSorted(arr,index+1);

        if(index==arr.length-1){
            return true;
        }
        if(arr[index]>arr[index+1]){
            return false;
        }
       return isSorted(arr, index+1);
    }
}
