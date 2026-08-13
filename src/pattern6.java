public class pattern6 {
    public static void main(){
        int n = 4;
        for(int row = 1; row <= n; row++){
            //space
            for(int col = 1; col <= row-1; col++){
                System.out.print("  ");
            }
            //star
            int sp = (row-1);
            for(int col = 1; col <= 2*n-row-sp; col++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
