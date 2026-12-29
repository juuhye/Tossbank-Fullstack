// * 조건문
// 조건식의 연산결과에 따라 실행할 문장이 달라져서 프로그램의 실행 흐름을 바꿀 수 있다.

import java.util.Scanner;

public class F_if_switch {

    // if문
    // if (조건이 참) {
    //      실행
    // }
    public static void exam1(){
        int score = 90;
        if(score >= 90){
            System.out.println("A학점");
        }
    }

    public static void exam2(){
        int score = 9;
        if(score >= 90){
            System.out.println("합격입니다");
        }else {
            System.out.println("불합격입니다");
        }
    }

    public static void exam3(){
        Scanner sc = new Scanner(System.in);
        int score = sc.nextInt();

        if(score >= 90){
            if(score >= 95){
                System.out.println("A++학점");
            }
            System.out.println("A학점");
        }else if(score >= 80){
            System.out.println("B학점");
        }else if(score >= 70){
            System.out.println("C학점");
        }else if(score >= 60){
            System.out.println("D학점");
        }else {
            System.out.println("불합격입니다");
        }
    }

    // switch-case
    // - switch : 조건식 결과값은 결과값이 반드시 정수 또는 문자열이어야한다.
    // - case : 정수 상수만 가능하며, 중복되지 않아야한다,
    public static void exam5(){
        Scanner sc = new Scanner(System.in);
        int menuNumber = sc.nextInt();

        switch (menuNumber){
            case 1:
                System.out.println("콜라");
                break;
            case 2:
                System.out.println("사이다");
                break;
            case 3:
                System.out.println("환타");
                break;
            default:
                System.out.println("잘 못 입력하셨습니다.");
        }

    }


    public static char getGrade(int score) {
        char result = 'F';

        if(score >= 90){
            result = 'A';
        }else if(score >= 80){
            result = 'B';
        }else if(score >= 70){
            result = 'C';
        }
        return result;
    }


    public static void practice1() {
        Scanner sc = new Scanner(System.in);
        int score = sc.nextInt();

        switch (getGrade(score)){
            case 'A':
                System.out.println("A학점");
                break;
            case 'B':
                System.out.println("B학점");
                break;
            case 'C':
                System.out.println("C학점");
                break;
            default: System.out.println("F학점");
        }
    }


    public static void exam6(){
        Scanner sc = new Scanner(System.in);
        int month = sc.nextInt();

        switch (month){
            case 1:
            case 2:
            case 3:
            case 4:
                System.out.println("1분기 입니다.");


        }


    }

    public static void main(String[] args) {
//        exam1();
//        exam2();
//        exam3();
//          practice1();
//        exam5();
            exam6();




    }
}
