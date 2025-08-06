public class Table {
    public static void main(String[] args) {
      //  printTable(5,10);
      String r=printTable2(5, 1);
      System.out.println(r);
    }
    static void printTable(int n,int i){
        //Base Case
        if(i==0){
            return ;
        }
        printTable(n,i-1);
        System.out.println(n+"*"+i+"="+n*i);
    }
    static String printTable2(int n,int i){
            if(i==11){
               return " ";
            }
           String r1= printTable2(n, i+1);

           return n+"*"+i+"="+n*i+"\n"+r1;
    }
}
