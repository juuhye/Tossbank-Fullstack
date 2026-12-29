// * String 클래스의 특징
// - 불변성(Immutable)
// String 객체가 생성되면 그 객체의 문자열 값은 변경할 수 없다.
// 문자열을 수정하려면 새로운 String객체를 생성해야한다.

// - 메모리 효율성
// 같은 값을 가진 String 값은 같은 메모리에서 공유된다.

public class L_String {
    // 1.charAt(int Index)
    // 문자열에서 특정 위치에 있는 문자를 반환한다.
    public static void exam1(){
        String str = "Hello";
        for(int i = 0; i < str.length(); i++){
            System.out.println(str.charAt(i));
        }
    }

    // 2. substring(int beginIndex, int endIndex)
    // 문자열의 특정 부분을 추출하여 반환한다.
    // beginIndex 포함, endIndex 미포함
    public static void exam2(){
        String str = "Algorithem";

        String sub = str.substring(0, 5);

        System.out.println(sub);

    }

    // 3. split(String regex)
    // 주어진 정규 표현식 기준으로 문자열을 분리하여 배열로 반환한다,
    public static void exam3(){
        String packet = "one#two#three";

        String[] split = packet.split("#");

        for(String s : split){
            System.out.println(s);
        }
    }

    // 4. toCharArray()
    // 문자열을 문자 배열로 반환한다.
    public static void exam4(){
        String str = "hello";
        char[] chars = str.toCharArray();

        for(char c : chars){
            System.out.println(c);
        }
    }


    // 5. equals(String targetStr)
    // 두 문자열의 값을 비교하여 같으면 True 다르면 False를 반환한다.
    public static void exam5(){
        String str1 = "hello1";
        String str2 = "hello2";

        System.out.println(str1.equals(str2));
    }

    // 6. contains(CharSequence s)
    // 문자열이 특정 문자열을 포함하고 있는지 확인한다.
    public static void exam6(){
        String str = "Hello";
        System.out.println(str.contains("ell"));
    }


    // 7. replace(char oldChar, char newChar)
    // 문자열 내의 특정 문자 또는 문자열을 다른 문자 또는 문자열로 대체한다.
    public static void exam7(){
        String str = "hello";
        String str2 = str.replace('h', 'H');
        System.out.println(str2);
    }

    // 8. indexOf(String str) 및 lastIndexOf(String str)
    // 특정 문자열이 처음 또는 마지막으로 나타나는 위치를 반환한다.
    public static void exam8(){
        String str = "hello";

        int indexL = str.indexOf('l');
        int lastIndexL = str.lastIndexOf('l');

        System.out.println(indexL);
        System.out.println(lastIndexL);
    }

    // 9. String Builder 및 StringBuffer
    // StringBuilder과 StringBuffer는 가변(mutable) 문자열을 다루기 위한 클래스이다.
    // StringBuilder는 성능이 우수하며, StringBuffer는 스레드 안전(thread-safe)한 버전이다.
    public static void exam9(){
        StringBuilder sb = new StringBuilder();
        sb.append("hello");
        sb.append(" world");
//        String result = sb.toString();
        System.out.println((sb));
    }

    // 10. reverse()
    // 문자열을 뒤집는다.
    // String 자체에는 reverse() 없지만, STringBuilder를 통해서 문자열을 뒤입을 수 있다.
    public static void exam10(){
        String str = "hello";
        StringBuilder sb = new StringBuilder(str);
        System.out.println(sb.reverse().toString());
    }

    // 11. compareTo(String anoter String)
    // 두 문자열을 사전적으로 비교하여, 현재 문자열이 더 작으면 음수(-1) 같으면 0, 더 크면 양수(1)를 반환한다.
    public static void exam11(){
        String str1 = "apple";
        String str2 = "banana";

        System.out.println(str1.compareTo(str2));
    }

    // 12. toLowerCase() / toUpperCase()
    // 문자열을 소문자 또는 대문자로 반환한다,
    public static void exam12(){
        String str = "Hello worlD";
        System.out.println(str.toLowerCase());
        System.out.println(str.toUpperCase());

    }
    public static void main(String[] args) {
//        exam1();
//        exam2();
//        exam3();
//        exam4();
//        exam5();
//        exam6();
//        exam7();
//        exam8();
//        exam9();
//        exam10();
//        exam11();
        exam12();
    }
}
