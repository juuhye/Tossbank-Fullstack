public class O_SelectionSort {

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
            selectionSort( copied );
            printArray( copied );
        }


        public static int[] copyArray(int[] origin){
            int[] copyAry = new int[origin.length];

            for(int i = 0; i < origin.length; i++){
                copyAry[i] = origin[i];
            }

            return copyAry;
        }

        // * 선택 정렬
        // i 번째 자리에 들어갈 값 = i ~ 끝 중 가장 작은 값 -> 찾아서 i번째와 스왑
        public static void selectionSort(int[] copied){
            for(int i = 0; i < copied.length - 1; i++){
                int idx = i;
                for(int j = i + 1; j < copied.length; j++){
                    if(copied[idx] > copied[j]) {
                        idx = j;
                    }
                }
                int temp = copied[i];
                copied[i] = copied[idx];
                copied[idx] = temp;
            }

        }

        static void main() {
            run(new int[]{5, 3, 8, 1, 9, 2});
        }
    }


