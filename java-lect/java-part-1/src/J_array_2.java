// * 다차원 배열


// 2차원 배열
// 타입 [][] 변수 이름 =


import java.util.Random;

public class J_array_2 {

    public static void exam1(){
        int[][] scores = new int[3][2];

        scores[0][0] = 10;
        scores[1][0] = 20;
        scores[2][0] = 30;

        scores[0][1] = 40;
        scores[1][1] = 50;
        scores[2][1] = 60;


        System.out.println(scores.length);
        System.out.println(scores[0].length);


        for(int i = 0;  i < scores.length; i++){
            for(int j = 0; j < scores[i].length; j++){
                System.out.println(scores[i][j]);
            }
        }
    }

    public static void exam2(){
        int[][] scores = {{1,2},{3,4}};

        for(int i = 0; i < scores.length; i++){
            for(int j = 0; j < scores[i].length; j++){
                System.out.println(scores[i][j]);
            }
        }
    }

    // 가변 배열
    // 2차원 이상의 다차원 배열을 생성할 때 전체 배열 차수 중 마지막 차수의 길이를 지정하지 않고,
    // 추후에 각기 다른 길이의 배열을 생성함으로써 고정된 형태가 아닌 유도적인 가변 배열을 구성할 수 있다.
    public static void exam3(){
        int[][] scores = new int[3][];

        scores[0] = new int[] {1, 2};
        scores[1] = new int[] {3, 4, 5, 6};
        scores[2] = new int[] {7, 8 ,9, 10};

        scores[0][0] = 100;
        scores[0][1] = 200;


        for(int i = 0; i < scores.length; i++){
            for(int j = 0; j < scores[i].length; j++){
                System.out.println(scores[i][j]);
            }
        }
    }

    public static void exam4(){
        int[][][] score = new int[2][2][2];

        int[][][] score2 = new int[2][2][];

    }

    public static char[][] makeBord(){
        char[][] array = new char[5][5];

        for(int i = 0; i < array.length; i++){
            for(int j = 0; j < array[i].length; j++){
                array[i][j] = '0';
            }
        }
        System.out.println(array[4][4]);
        return array;
    }

    public static void printBoard(char[][] board){
        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[i].length; j++){
                System.out.print(board[i][j] + " ");

            }
            System.out.println("\n");
        }
    }

    public static void exam6(){
        char[][] board = makeBord();
        printBoard(board);
    }


    public static void exam7(){
        char[][] array = makeBord();
        int row = 2;

        for(int i = 0; i < array[row].length; i++){
            array[row][i] = 'X';
        }

        printBoard(array);
    }


    public static void exam8(){
        char[][] board = makeBord();
        int col = 2;

        for(int i = 0; i < board.length; i++){
            board[i][col] = 'X';
        }

        printBoard(board);

    }

    public static void exam9(){
        char [][] board = makeBord();

        for(int i = 0; i <board.length; i++){
                board[i][i] = 'X';
        }
        printBoard(board);
    }


    public static void exam10(){
        char [][] board = makeBord();

        for(int i = 0; i < board.length; i++) {
           board[i][(board.length - i) - 1] = 'X';
        }
        printBoard(board);
    }

    public static void exam11(){
        char [][] board = makeBord();

        for(int i = 0; i <board.length; i++){
            board[i][i] = 'X';
            board[i][(board.length - i) - 1] = 'X';
        }
        printBoard(board);
    }

    // * 셔플
    public static void exam12(){
        int[][] array = new int [5][5];
        int num = 1;

//        System.out.println(array[].length);
            for(int i = 0;  i < array.length; i++){
                for(int j = 0; j < array[i].length; j++){
                    array[i][j] = num;
                    num++;

                }
            }

            Random rand = new Random();
            for(int i = 0; i < array.length; i++) {
                for(int j = 0; j < array[i].length; j++) {
                    int row = rand.nextInt(array.length);
                    int col = rand.nextInt(array[i].length);

                    int temp = array[i][j];
                     array[row][col] = array[i][j];
                     array[i][j] = temp;
                }
            }



            for(int i = 0; i < array.length; i++){
                for(int j = 0; j < array[i].length; j++){
                    System.out.printf("%3d", array[i][j]);
                }
                System.out.println();
            }

    }




    public static void main(String[] args) {
        exam9();
        exam10();
        exam11();
        exam12();
    }
}
