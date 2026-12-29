// * 배열
// 같은 타입의 여러 변수를 하나의 묶으로 다루는 것
// 변수와 달리 배열은 각 저장공간이 연속적으로 배치되어 있다.

// - 주소 간격 = 요소 타입의 크기 (int는 4byte라서 4씩 차이가 난다.)
// int[] score = new int[3];
// 배열의 첫번째 주소를 알면 나머지 주소를 알 수 있다.

// * 배열의 생성
// 타입[] 변수이름  = new 타입[길이]



public class J_array {
    public static void exam1(){

        // int eng, int math, int sci
        int[] scores = new int[3];

        scores[0] = 10;
        scores[1] = 20;
        scores[2] = 30;

        System.out.println(scores); // 메모리 주소
        System.out.println(scores[0]);
        System.out.println(scores[1]);
        System.out.println(scores[2]);
    }


    public static void exam2(){
        int[] scores = {10, 20, 30};
        System.out.println(scores.length);


        for(int i = 0;  i < scores.length; i++){
            System.out.println(scores[i]);
        }
    }


    public static void exam3(){
        int[] scores = new int[3];

        for(int i = 0; i < scores.length; i++ ){
            scores[i] = (i+1) * 10;

            System.out.println(i+ "번째 : " + scores[i]);
        }

        for(int score : scores){
            System.out.println(score);
        }
    }

    public static void exam4(){
        char[] chars = {'a', 'b', 'c', 'd'};

        int len = chars.length-1;

        for(int i = len; i >= 0; i--){
            System.out.println(chars[i]);
        }
    }

    public static void exam5(){
        char[] chars = {'a', 'b', 'c', 'd'};

        for(char c: chars){
            System.out.println(c);
        }
    }

    public static void exam6(){
        String[] words = {"appel", "banana", "orange"};

        for(int i = 0; i < words.length; i++){
            System.out.println(words[i]);
        }

        for(String word: words){
            System.out.println(word);
        }
    }

    // Call by Value: int num => 기본형 90
    // Call by Reference: int[] => new => 참조형(주소를 담고있다)
    public static void exam7(){
        int[] scores = {10, 20, 30}; // 참조형 -> 메모리의 주소
        int num = 20; // 기본형

        for(int i = 0; i < scores.length; i++){
            System.out.println(scores[i]);
        }

        exam7_sub(scores, num);
    }


    public static void exam7_sub(int[] scores, int num){
        scores[1] = 90;
        num = 90;

        System.out.println("==========================");
        for(int i = 0; i < scores.length; i++){
            System.out.println(scores[i]);
        }

        System.out.println("==========================");
        System.out.println(num);
    }

    // 스왑(swap): 두 저장공간의 값을 서로 바꾸기
    public static void exam8(){
        char a = 'a';
        char b = 'b';
        char temp = a;

        a = b;
        b = temp;

//        System.out.println(a);
//        System.out.println(b);


        int[] nums = {1, 2, 3, 4, 5};
        int temp2 = nums[0];

        nums[0] = nums[4];
        nums[4] = temp2;
//
//        for(int i = 0; i < nums.length; i++){
//            System.out.println(nums[i]);
//        }




    }

    public static void exam9(){
        int[] arr = {1,2,3,4,5};
        int temp;

        for(int i = 0; i < arr.length / 2; i++){
                temp = arr[i];
                arr[i] = arr[arr.length - (i + 1)];
                arr[(arr.length - (i + 1))] = temp;
        }

        for(int i = 0; i < arr.length; i++){
            System.out.println(arr[i]);
        }
    }


    public static void main(String[] args) {
        exam9();
    }
}
