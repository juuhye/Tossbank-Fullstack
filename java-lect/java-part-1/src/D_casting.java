// *형변환
// 변수 또는 상수 타입을 다른 타입으로 변환하는 것.
// 기본형에서 boolean을 제외한 나머지 타입들은 서로 형변환이 가능하다.


// *암시적(자동) 형변환과 명시적 형변환(강제)이 있다.
// - 암시적 형변환 : 더 작은 자료형이 더 큰 자료형으로 변환할때 자동으로 이루어진다. (크기)
// - 명시적 형변환 : 더 큰 자료형을 더 작은 자료형으로 변환할 때 명시적으로 해야 이루어진다.

public class D_casting {
    public static void main(String[] args) {

        // 명시적 형변환
        double b = 3.14;
        int score = (int) b;
        System.out.println(score);


        int n = 65;
        char  c = (char) n;
        System.out.println(c);


        // char -> int
        char c2 = 'A';
        int n2 = c2;
        System.out.println(n2);


        float fl = 203.3f;
        int n3 = (int) fl;
        System.out.println(n2);

        int n4 = 33;
        float fl2 = n4;
        System.out.println(fl2);



    }
}
