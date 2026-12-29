// * 반복문
// 어떤 작업이 반복적으로 수행되도록 할 때 사용된다.


import java.util.Scanner;

public class G_loop {

    public static void exam1(){
        for(int i = 0;  i < 10; i++ ){
            System.out.println("cnt :" + i);
        }
    }

    public static void exam2(){
        for(int i = 1;  i < 10; i++ ){
            System.out.printf("2 X %d = %d\n", i, i*2);
        }
    }

    public static void exam3(){
        for(int dan = 2; dan < 10; dan++){
            System.out.printf("=====%d단===== \n", dan);
            for(int j = 1; j < 10; j++){
                System.out.printf("%d X %d = %d\n", dan, j, dan*j);
            }
        }
    }


    public static void exam4(){
        for(int i = 1; i<=100; i++){
            if(i % 2 != 1){
                continue;
            }
            System.out.println(i);
        }
    }

    public static void practice2(){
        for(int i = 1; i <= 100; i++){
            if(i%2 == 0){
                continue;
            }
            System.out.println(i);
        }
    }


    public static void exam5(){
        for(int i = 1; i <= 100; i++){
            if(i == 30) break;

            System.out.println(i);
        }
        System.out.println("탈출한다.");
    }



    public static void exam6(){
        for(int i = 0; i < 3; i++){
            System.out.printf("%d 첫번째 루프", i);
            for(int j = 0; j < 3; j++){
                System.out.printf("%d 두번째 루프", j);
                for(int k = 1; k < 3; k++){
                    System.out.printf("%d 세번째 루프", k);
                }
            }
        }
    }


    public static void exam7(){
        int i = 0;
        for(; i < 3;){
            System.out.println(i++);
        }
    }


    public static void exam8(){
        int i = 0;

        for(;;){
            if(i > 10)break;
            System.out.println(i++);
        }
    }


    public static void exam9(){
        int i = 0;

        for(; true ;){
            System.out.println(i++);
        }
    }


    public static void practice3 (){

        for(int i = 9; i > 0; i--){
            System.out.println("\n");
            for(int j = 9; j > 0; j--){
                System.out.printf("%d X %d = %d\n", i, j , i*j);
            }
        }
    }


    public static void exam10(){
        int cnt = 0;
        while (cnt <= 10){
            System.out.println(cnt);
            cnt++;
        }
    }


    public static void exam11(){
        int  i = 1;
        while(i <= 9){
            System.out.printf("2 X %d = %d", i, i*2);
            i++;
        }
    }


    public static void practice5(){
        int i = 1;

        while(i <= 9){
            int j = 1;
            while (j <=9){
                System.out.printf("%d X %d = %d \n", i, j, i*j);
                j++;
            }
            i++;
        }
    }



    public static void exam13(){
        int i = 10;
        while(--i > 0){
            System.out.println(i);
        }
        System.out.println("===================");
        i = 10;
        while(i-- > 0){
            System.out.println(i);
        }
    }



    public static void practice6(){
        Scanner sc = new Scanner(System.in);
        boolean state = true;

        while (true){
            int i = sc.nextInt();
            if(i == 0) break;

            int result = 0;
            for(; i > 0; i--){
                result += i;
            }
            System.out.println(result);

        }
    }


    public static void practice7(){
        Scanner sc = new Scanner(System.in);

        while(true){
            int dan = sc.nextInt();
            if(dan == 0) break;

            for(int i = 1; i <= 9; i++){
                System.out.printf("%d X %d = %d\n", dan, i, dan * i);
            }
        }
    }


    public static void practice8(){
        int i = 1;
        while(i < 10){
            i++;
            if(i % 2 != 0){
                continue;
            }
            System.out.println(i);
        }
    }


    public static void exam14(){
        int i = 0;

        do{
            System.out.println("0이 아닐때 ");
        }while (i != 0);
    }


    public static void main(String[] args) {
        exam14();
    }
}
