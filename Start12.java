public class Start12 {
    public static void main(String[] args) {
        fun(1,1);
    }
    static void fun(int r,int c){
        if(r==6){
            return;
        }
        if(c<=r){
            System.out.print("*"+" ");
            fun(r,c+1);
        }else{
            System.out.println();
            fun(r+1,1);
        }
    }
}
