import java.util.Arrays;
public class SearchOCCurrence {
    static int [] searchOCurr(int [] arr,int index,int val){
                 return helper(arr,index,val,0);
    }
    //helper  function
    static int [] helper(int [] arr,int val,int index,int count){
            if(index==arr.length){
                int result []=new int [count];
                return result;
            }
            if(arr[index]==val){
                count++;
            }
            int result[] =helper(arr,index+1,val,count);
            //BacTrack
            if(arr[index]==val){
                result[count-1]=index;
            }
            return result;

    }
    
    public static void main(String[] args) {
        int arr[]={10,20,90,10,100,10,77,10,66};
        int result[]=searchOCurr(arr,0,10);
        System.out.println(Arrays.toString(result));

    }
}
