public class pattern10 {
    public static void main(){
        int n = 4;
        //upper part
        for(int row = 1; row<=n; row++){
            //initial spaces
            for(int col =1; col<=n-row; col++){
                System.out.print("  ");
            }
            if(row==1){
                for(int col =1; col<=2*row-1; col++) {
                    System.out.print("* ");
                }
            }else{
                System.out.print("* ");

                //middle spaces
                for(int col = 1; col<=2*row-3; col++){
                    System.out.print("  ");
                }

                System.out.print("* ");
            }
            System.out.println();
        }
        //lower part
        for(int row = 1; row<=n-1; row++){
            //initial spaces
            for(int col = 1; col<=row; col++){
                System.out.print("  ");
            }
            //last row
            if(row==n-1){
                System.out.print("* ");
            }
            else{//middle  row spaces and stars
                System.out.print("* ");
                for(int col=1; col<=(2*(n-row)-3); col++){
                    System.out.print("  ");
                }
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
