public class Start11 {
    public static void main(String[] args) {
       diam(7);
    }
    static void diam(int n){
        for(int i=1;i<=n;i++){
            for(int sp=i;sp<=n;sp++){
                System.out.print(" ");
            }
            for(int j=1;j<=2*i-1;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=n-1;i>0;i--){
            for(int sp=1;sp<=n-i;sp++){
                System.out.print(" ");
            }
            for(int j=1;j<=2*i-1;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
