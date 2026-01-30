public class Star13 {
    public static void main(String[] args) {
        square(1,1);
    }
    static void square(int r,int c){
        if(r==6){
            return;
        }
        if(c<6){
            System.out.print("*"+" ");
            square(r,c+1);
        }else{
            System.out.println();
            square(r+1,1);
        }
    }
}
