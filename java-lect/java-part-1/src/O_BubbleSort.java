public class O_BubbleSort {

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
            bubbleSort( copied );
            printArray( copied );
        }


        public static int[] copyArray(int[] origin){
            int[] copyAry = new int[origin.length];
            for(int i = 0; i < origin.length; i++){
                copyAry[i] = origin[i];
            }

            return copyAry;
        }

        // * 버블정렬
        // 옆 칸끼리 비교해서 큰 값을 뒤로 보낸다.
        // 한 회전이 끝나면 가장 큰 값이 맨 뒤로 고정된다.
        // 한 회전 동안 스왑이 한번도 없었다면 이미 정렬된 상태 -> 바로 멈
        public static void bubbleSort(int[] arr){
            boolean swapped = false;
            for(int i = 0; i < arr.length - 1; i++){
                for(int j = 0; j < arr.length - 1 -i; j++){
                    if(arr[j] > arr[j+1]){
                        int temp = arr[j];
                        arr[j] = arr[j+1];
                        arr[j+1] = temp;
                        swapped = true;
                    }
                }
                if(!swapped) break;
            }
        }



        static void main() {
            run(new int[]{5, 3, 8, 1, 9, 2});
        }
    }


