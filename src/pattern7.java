public class pattern7 {
    public static void main(){
        int n = 5;
        for(int row = 1; row <= n; row++){
            if(row==1 || row == 2 || row == n){
                for(int col = 1; col <= row; col++){
                    System.out.print("* ");
                }
            }else{
                //print 1 star
                System.out.print("* ");
                //print spaces
                for(int col = 1; col <= row-2; col++){
                    System.out.print("  ");
                }
                //print 1 star
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
