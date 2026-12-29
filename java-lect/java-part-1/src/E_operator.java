// * 연산자

// - 산술 연산자: +, -, *, /, %
// - 단항 연산자: ++, --
// - 비교 연산자: >, <, <=, >=, !=, ==
// - 대입 연산자: =
// - 기타 연산자: 조건? :, 복합 대입 연산자

public class E_operator {
    //산술 연산자
    public static void exam1(){
        int a = 10;
        int b = 3;

        System.out.printf("%d + %d = %d\n", a, b, a+b);
        System.out.printf("%d - %d = %d\n", a, b, a-b);
        System.out.printf("%d * %d = %d\n", a, b, a*b);
        System.out.printf("%d / %d = %f\n", a, b, (float)a/b);
        System.out.printf("%d %% %d = %d\n", a, b, a%b);
    }

    public static void exam2() {
        int i = 5;
        System.out.println(i);

        System.out.println("전위형:" + ++i);
        System.out.println(i);
        System.out.println("후위형:" + i++);
        System.out.println(i);

        i = i + 1;
        i += i;
        System.out.println(i);



        System.out.println(i);

        System.out.println("전위형:" + --i);
        System.out.println(i);
        System.out.println("후위형:" + i--);
        System.out.println(i);

        i = i - 1;
        i -= i;
        System.out.println(i);
    }


    public static void exam3(){
        System.out.printf("10 == 10.0\t %b \n", 10 == 10.0f);
        System.out.printf("'0' == 0 \t %b \n", '0' == 0);
        System.out.printf("'A' == 'B' \t %b \n", 'A' > 'B');
        System.out.printf("'A' == 65 \t %b \n", 'A' == 65);
        System.out.printf("'A'+1 != 'B' \t %b \n", 'A'+1 != 'B');
    }


    public static void exam4(){
        String str1 = new String("Hello");
        String str2 = new String("Hello");
        System.out.println(str1 == str2);

        String str3 = "Hello";
        String str4 = "Hello";
        System.out.println(str3 == str4);

        System.out.println(str1.equals(str2));

    }

    public static void exam5(){
        boolean a = true;
        boolean b = false;
        boolean c = true;

        System.out.println("a && b :" + (a && b));
        System.out.println("c && a :" + (c && a));

        System.out.println("a || b :" + (a || b));
        System.out.println("c || a :" + (c || a));

        System.out.println("!a :" + (!a));
        System.out.println("!b :" + (!b));

    }

    public static void main(String[] args) {
        exam1();

        exam2();

        exam3();

        exam4();

        exam5();
    }
}
