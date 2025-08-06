public class Search {
    static int search(int arr[], int index, int val) {
        //Base Case
        if(index==arr.length){
           return -1;
        }
          if(arr[index]==val){
            return index;
          }
         return search(arr, index+1, val);
    } static int searchCount(int arr[], int index, int val) {
        //Base Case
        if(arr.length==index){
            return 0;
        }
        int count= searchCount(arr, index+1, val);
        if(arr[index]==val){
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        int arr[]={90,100,30,88,555,100,88,90,88};
        int val=88;
        // int index=search(arr, 0, val);
       // System.out.println(index>=0 ?"Found":"Not found");
       System.out.println(search(arr, 0, val));

    }
}
