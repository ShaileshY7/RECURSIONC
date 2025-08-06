public class ArrayTraverse {
    public static void main(String[] args) {
        int [] array = {1, 2, 3, 4, 5};
        traverse(array, 0);
    }
    static void traverse(int[] a,int index) {
        if(index==a.length) {
            return;
        }
        System.out.println(a[index]);
        traverse(a, index+1);
    }
}
