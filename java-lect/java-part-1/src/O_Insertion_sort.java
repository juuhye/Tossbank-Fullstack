public class O_Insertion_sort {
    public static void printArray(int[] origin){
        System.out.print("[");
        for(int i = 0; i < origin.length; i++){
            System.out.print(origin[i]);

            if(i < origin.length - 1){
                System.out.print(",");
            }
        }
        System.out.print("]\n");

    }


    public static void run(int[] origin){
        System.out.print("[원본] : ");
        printArray(origin);

        System.out.printf("[정렬] : ");
        int[] copied = copyArray(origin);
        insertionSort( copied );
        printArray( copied );
    }


    public static int[] copyArray(int[] origin){
        int[] copyAry = new int[origin.length];

        for(int i = 0; i < origin.length; i++){
            copyAry[i] = origin[i];
        }

        return copyAry;
    }


    // * 삽입정렬
    // 기준의 앞쪽은 이미 정렬된 상태. i번째 값(key)을 앞쪽 알맞은 자리에 끼워 넣는다.
    // key보다 큰 값들은 한 칸씩 뒤로 민다.
    public static void insertionSort(int[] copied){
        for(int i = 1; i < copied.length; i++){
            int key = copied[i];
            int j = i -1;
            while(j >= 0){
                if(copied[j] > key){
                    copied[j+1] = copied[j];
                    j--;
                }else {
                    break;
                }
            }
            copied[j + 1] = key;
        }
    }


    static void main() {
        run(new int[]{5, 3, 8, 1, 9, 2});
    }
}
