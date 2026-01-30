public class Star2 {
    public static void main(String[] args) {
//        for(int i=5;i>=0;i--){
//            for(int j=1;j<=i;j++){
//                System.out.print("*"+" ");
//            }
//            System.out.println();
//        }
        print(5,1);
    }
    static void print(int r,int c){
        if(r==0){
            return;
        }
        if(c<=r){
            System.out.print("*"+" ");
            print(r,c+1);
        }
        else{
            System.out.println();
            print(r-1,1);
        }
    }
}
