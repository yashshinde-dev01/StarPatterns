//public class Stars {
//    public static void main(String[] args) {
//       pattern1(4);
//    }
//    static void pattern1(int n){
//        for(int row=1;row<=n;row++){
//            for(int col=1;col<=row;col++){
//                System.out.print("*");
//            }
//            System.out.println();
//        }
//    }
//}

//pattern 2

//public class Stars{
//    public static void main(String[] args) {
//        pattern(5);
//    }
//    static void pattern(int n){
//        for(int row=1;row<=n;row++){
//            for(int col=1;col<=n;col++){
//                System.out.print("*");
//            }
//            System.out.println();
//        }
//    }
//}

// pattern 3

//public class Stars{
//    public static void main(String[] args) {
//        pattern3(5);
//    }
//    static void pattern3(int n){
//        for(int row=1;row<=n;row++){
//            for(int col=n-row+1;col>=1;col--){
//                System.out.print("*");
//            }
//            System.out.println();
//        }
//    }
//}

// pattern 4

//public class Stars{
//    public static void main(String[] args) {
//        pattern4(5);
//    }
//    static void pattern4(int n){
//        for(int row=1;row<=n;row++){
//            for(int col=1;col<=row;col++){
//                System.out.print(col);
//            }
//            System.out.println();
//        }
//    }
//}

// pattern  5

import javax.print.attribute.standard.NumberOfDocuments;

//public class Stars{
//    public static void main(String[] args) {
//      pattern5(5);
//    }
//    static void pattern5(int n){
//        for(int i=1;i<2*n;i++){
//            int numofcolinrow=i>n ? 2*n-i : i;
//            for(int j = 1; j<=numofcolinrow; j++){
//                System.out.print( "*" );
//            }
//            System.out.println();
//        }
//    }
//}

// pattern 6

//public class Stars{
//    public static void main(String[] args) {
//        pattern6(5);
//    }
//    static void pattern6(int n){
//        for(int i=1;i<2*n;i++){
//            int c=i>n ? 2*n-i:i;
//            // giving a space or proint a space first
//            int spaces=n-c;
//            for(int s=0;s<spaces;s++){
//                System.out.print(" ");
//            }
//            for(int j=1;j<=2*c-1;j++){
//                System.out.print("*");
//            }
//            System.out.println();
//        }
//    }
//}

// pattern 7

public class Stars{
    public static void main(String[] args) {
        pattern7(5);
    }
    static void  pattern7(int n){
        for(int row=1;row<=n;row++){
            for(int sp=0;sp<n-row;sp++){
                System.out.print(" "+" ");
            }
            for(int col=row;col>=1;col--){
                System.out.print(col+" ");
            }
            for(int col=2;col<=row;col++){
                System.out.print(col+" ");
            }
            System.out.println();
        }
    }
}

