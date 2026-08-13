public class pattern11 {
    public static void main(){
        int n = 4;
        //upper part
        for(int row = 1; row<=n; row++){
            //part 1
            for(int col=1; col<=row; col++){
                System.out.print("* ");
            }
            //part 2
            for(int col =1; col<=2*(n-row); col++){
                System.out.print("  ");
            }
            //part 3
            for(int col = 1; col<=row; col++){
                System.out.print("* ");
            }
            System.out.println();
        }
        //lower inverted part
        for(int row = 1; row<=n; row++){
            //part 4
            for(int col = 1; col<=n-row+1; col++){
                System.out.print("* ");
            }
            //part 5
            for(int col=1; col<=2*row-2; col++){
                System.out.print("  ");
            }
            //part 6
            for(int col=1; col<=n-row+1; col++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
