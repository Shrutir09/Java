public class pattern2 {
    public static void main(){
        int n = 6;
        for(int row = 1; row<=n; row++){
            for(int col=1; col<=n+2; col++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
