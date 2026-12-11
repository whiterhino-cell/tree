package katulal;

public class DefineArray {
    public static void main(String[] args) {
        int []arr=new int[7];
        for (int x :arr) {
            System.out.print(x+" , ");
        }
        System.out.println();
        boolean []bool=new boolean[7];
        for (boolean x :bool) {
            System.out.print(x+" , ");
        }
    }
}
