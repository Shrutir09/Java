public class pattern17 {
    public static void main(){
        int n = 4;
        for(int row = 1; row <=  n; row++){
            //spaces
            for(int col = 1; col <= n-row; col++){
                System.out.print("  ");
            }
            //digits
            for(int col = 1; col <= 2*row-1; col++){
                System.out.print(row+" ");
            }
            System.out.println();
        }
    }
}
