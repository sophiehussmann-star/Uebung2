package p3;

public class P3_main {
    public static <string> void main(String[] args) {
        int i = 1;
        int j = 2;
        int k = 3;


        if(i<j){
            System.out.println("A");
        }
        if(i<k){
            System.out.println("B");
        }
        if(j<k){
            System.out.println("C");
            /*Kombinationen
            1. i<j<k -> int i=1; int j=2; int k=3; ABC
            2. i<k<j -> int i=1; int k=2; int j=3; AB
            3. j<i<k ; BC
            4. k<i<j ; A
            5. k<j<i ;
            6. j<k<i ; C
             */
        }
    }
}
