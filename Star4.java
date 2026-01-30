public class Star4 {
    public static void main(String[] args) {
      star(5);
    }
    static void star(int n){
        for(int i=1;i<n+1;i++){
            for(int sp=1;sp<=2*(n-i+1);sp++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("*"+" ");
            }
            System.out.println();
        }
    }
}
