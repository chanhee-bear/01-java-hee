package ch08;

public class ForSolve {
    public static void main(String[] args){
        // 1~100 합계
        int sum1 = 0;
        for(int i = 1; i <= 100; i++){
            sum1 += i;
        }
        System.out.println("1~100 합계 = " + sum1);


        // 1~100 홀수 합계

        int sum2 = 0;
        for(int i = 1; i<= 100; i++){ //if문 안쓸경우: (int i = 1; i <= 100; i += 2) 이렇게 써도됨.
            if(i % 2 == 1){
                sum2 += i;
            }
        }
        System.out.println("1~100 홀수 합계 = " + sum2);


        // 1~100 짝수 합계
        int sum3 = 0;
        for(int i = 1; i<= 100; i++){ //if문 안쓸경우: (int i = 2; i <= 100; i += 2) 이렇게 써도됨.
            if(i % 2 == 0){
                sum3 += i;
            }
        }
        System.out.println("1~100 짝수 합계 = " + sum3);
    }
}
