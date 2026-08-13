public class pattern18 {
    public static void main(){
        int n = 4;
        for(int row = 1; row <= n; row++){
            //part 1
            for(int col = 1; col <= n-row; col++){
                System.out.print("  ");
            }
            //part 2
            for(int col = 1; col<=row; col++){
                char ch = (char)(64+col);
                System.out.print(ch+" ");

            }
            //part 3
            for(int col = row-1; col >= 1; col--){
                char ch = (char)(64+col);

                System.out.print(ch+" ");
            }
            System.out.println();
        }
    }
}
