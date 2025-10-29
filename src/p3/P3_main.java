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
            3. j<i<k -> int j=1; int i=2; int k=3; BC
            4. k<i<j -> int k=1; int i=2; int j=3; A
            5. k<j<i -> int k=1; int j=2; int i=3;
            6. j<k<i -> int j=1; int k=2; int i=3; C
             */
        }
    }
}
