import java.util.Random;

public class N_bingo {

    static final int SIZE = 5;
    static final int GOAL = 3;

    public static void fillBoard(int[][] board){
        int num = 1;
        for(int i = 0; i < SIZE; i++){
            for(int j = 0; j < SIZE; j++){
                board[i][j] = num;
                num++;
            }
        }
    }

    public static void shuffleBoard(int[][] board){
        Random rand = new Random();

        for(int i = 0; i < 50;  i++){
            int row1 = rand.nextInt(5);
            int col1 = rand.nextInt(5);
            int row2 = rand.nextInt(5);
            int col2 = rand.nextInt(5);

            int temp = board[row1][col1];
            board[row1][col1] = board[row2][col2];
            board[row2][col2] = temp;
        }
    }


    public static void printBoard(int[][] board){
        for(int i = 0; i < SIZE; i++){
            System.out.println("\n");
            for(int j = 0; j < SIZE; j++){
                System.out.printf("%3d",board[i][j]);
            }
        }
    }

    public static int countBingo(int[][] board){
        int bingo = 0;

        for(int i = 0; i < SIZE; i++){
            board[1][i] = '0';
            bingo++;
            if(bingo >= 5){

            }
        }



        return bingo;
    }

    public static void main(String[] args) {
        int[][] board = new int[SIZE][SIZE];

        fillBoard(board);
        shuffleBoard(board);
        printBoard(board);

        int count = 0;

        while(true){
            printBoard(board);
            int bingo = countBingo(board);
            System.out.println("현재 빙고 : " +  bingo + "줄");

            if(bingo >= 3){
               System.out.printf("빙고 %d줄 완성! %d번만에 성공했습니다.", bingo, countBingo);
               return;
            }
        }
    }
}
