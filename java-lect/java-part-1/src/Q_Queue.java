public class Q_Queue {
    // [요구사항]
    // 배열로 큐와 원형 큐를 직접 구현한다.
    static final int SIZE = 5;

    // =========== [큐] ===========
    // 먼저 넣은 것이 먼저 나온다. (FIFO : First In First Out)
    // 꺼낼 때마다 뒤 값들을 한 칸씩 앞으로 당긴다.
    static int[] queue = new int[SIZE];
    static int queueCount = 0;


    public static void enqueue(int value){
        if(queueCount == SIZE) {
            System.out.println("큐가 가득 찼습니다.");
            return;
        }

        queue[queueCount] = value;
        queueCount++;
    }

    public static int dequeue(){
        if(queueCount == 0){
            System.out.println("큐가 비어 있습니다.");
            return -1;
        }

        int value = queue[0];

        for(int i = 0; i < queueCount - 1; i++){
            queue[i] = queue[i+1];
        }

        return value;
    }


    public static void printQueue(){
        for(int i = 0; i < queueCount; i++){
            System.out.print(queue[i]);
            if(i < queueCount - 1){
                System.out.print(", ");
            }
        }
    }

    static void main() {
        System.out.println("=========== [큐] ===========");

        // 값을 넣는 것 -> enqueue
        enqueue(1);
        enqueue(2);
        enqueue(3);

        // 값을 꺼내는 것 -> dequeue
        printQueue();
        System.out.println("\ndequeue : " + dequeue());
        printQueue();

    }
}
