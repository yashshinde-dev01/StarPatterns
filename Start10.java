public class Start10 {
    public static void main(String[] args) {
      upper(7);
      lower(7);
    }
    static void upper(int n){
        for(int i=1;i<=n;i++){
            for(int sp=1;sp<=i;sp++){
                System.out.print(" ");
            }
            for(int j=i;j<=n;j++){
                System.out.print("*"+" ");
            }
            System.out.println();
        }
    }
    static void lower(int n){
        for(int i=1;i<=n;i++){
            for(int sp=i;sp<=n;sp++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("*"+" ");
            }
            System.out.println();
        }
    }
}
