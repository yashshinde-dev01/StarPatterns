public class Star1 {
    public static void main(String[] args) {
//        for(int i=1;i<6;i++){
//            for(int j=1;j<=i;j++){
//                System.out.print("*"+" ");
//            }
//            System.out.println();
//        }

        // recurrsively
        print(1,1);

    }
    static void print(int r,int c){
        if(r==6){
            return;
        }
        if(c<=r){
            System.out.print("*"+" ");
            print(r,c+1);
        }else{
            System.out.println();
            print(r+1,1);
        }
    }
}
