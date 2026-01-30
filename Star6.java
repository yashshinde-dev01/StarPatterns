public class Star6 {
    public static void main(String[] args) {
        int n=7;
        for(int i=n;i>0;i--){
            for(int sp=i;sp<n;sp++){
                System.out.print(" ");
            }
            for(int j=1;j<=(2*i-1);j++){
                System.out.print("*"+" ");
            }
            System.out.println();
        }
    }
}
