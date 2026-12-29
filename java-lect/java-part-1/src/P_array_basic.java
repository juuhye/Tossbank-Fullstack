package src;

public class P_array_basic {
    // 점수 출력
    public static void printArray(int[] scores){
        System.out.printf("[");
        for(int i = 0; i < scores.length; i++){
            System.out.print(scores[i]);
            if(i < scores.length -1){
                System.out.print(",");
            }
        }
        System.out.println("]");
    }

    // 평균 구하기
    public static double average(int[] scores){
        double sum = sum(scores);
        return sum / scores.length;
    }
    // 합계 구하기
    public static int sum(int[] scores){
        int sum = 0;
        for(int i = 0; i < scores.length; i++){
            sum += scores[i];
        }
        return sum;
    }

    // 최대값
    public static int maxIndex(int[] scores){
        int max = 0;
        for(int i = 0; i < scores.length; i++){
            if(max < scores[i]){
                max = scores[i];
            }
        }

        return max;
    }

    // 최저값
    public static int minIndex(int[] scores){
        int min = scores[0];
        for(int i = 0; i < scores.length; i++){
            if(min > scores[i]){
                min = scores[i];
            }
        }

        return min;
    }

    static void main(String[] args) {
        int[] scores = {85, 92, 78, 64, 99, 71, 84};

        System.out.printf("점수 : ");

        printArray(scores);

        double avg = average(scores);
        System.out.println("합계 : " + sum(scores));
        System.out.printf("평균 : %.2f\n", avg);

        int maxIdx = maxIndex(scores);
        int minIdx = minIndex(scores);
        System.out.println("최고값 : " + maxIdx);
        System.out.printf("최저값 : " + minIdx);

    }
}
