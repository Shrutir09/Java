public class pattern8 {
    public static void main(){
        int n = 5;

        for(int row=1; row<=n; row++){
            //spaces
            for(int col = 1; col<=n-row; col++){
                System.out.print("  ");
            }
            if(row==1 || row==n){
                for(int col=1; col<=2*row-1; col++){
                    System.out.print("* ");
                }
            }else{//middle rows
                //1st star
                System.out.print("* ");
                //middle spaces
                for(int col = 1; col<=(2*row-3); col++){
                    System.out.print("  ");
                }
                //last star
                System.out.print("* ");
            }
            System.out.println();

        }
    }
}
