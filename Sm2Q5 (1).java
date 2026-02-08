public class Sm2Q5 {
    public static int add(int A , int B){
        return A+B;
    }
     public static int multiply(int C , int D){
        return C*D;
    }
     public static int square(int E ){
            return E*E;
    }

    public static void main(String[] args){
        int C= 3;
        int D= 4;

        int multi = multiply(C,D);

        int V = 5;
        int N = 7;
        int multi2 = multiply(V , N );

        int ADD1 = add(multi, multi2);

        int X = square(ADD1);

        System.out.println("Answer of question 1  - " +X);

        int A =4;
        int B = 7;

        int ADD2 = add(A,B);
         int F = 8;
         int p = 3;

         int ADD3 = add(A,B);

        int Sq1 = square(ADD3);
        int Sq2 = square(ADD2);

         int Y = add(Sq1, Sq2);

         System.out.println("Answer of question 2  - " + Y);



        }

    }



    
            
     
    
    
    

