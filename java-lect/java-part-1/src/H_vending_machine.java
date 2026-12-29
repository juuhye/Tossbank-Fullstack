import java.util.Scanner;

public class H_vending_machine {
    static final int COKE = 500, CIDER = 500, FANTA = 300, WATER = 200;

    public static void printMenu(int totalMoney){
        System.out.println("================= 자판기 =================");
        System.out.println("[1] 콜라: 500, [2] 사이다: 500, [3] 환타: 300, [4] 물: 200");
        System.out.println("[5] 돈 넣기, [6] 종료");
        System.out.println("현재 금액: " + totalMoney + "원");
        System.out.println("=======================================");
    }


    public static int getChoice(){
        System.out.println("원하는 메뉴를 선택하세요!");
        Scanner sc = new Scanner(System.in);

        return sc.nextInt();
    }


    public static int getMoney(){
        System.out.println("돈을 투입하여 주세요!");
        Scanner sc = new Scanner(System.in);

        return sc.nextInt();
    }

    public static int calcMoney(int totalMoney, int drink){
        if(totalMoney < drink){
            System.out.println("잔돈이 부족합니다.");
            return totalMoney;
        }else {
            System.out.println(totalMoney - drink);
            return totalMoney - drink;
        }
    }



    public static void main(String[] args) {
        int totalMoney = 0;
        printMenu(totalMoney);

        int result = -1; // 초기화
        totalMoney = getMoney();

        while(true){
            int choice = getChoice();

            switch (choice){
                case 1 :
                    System.out.println("콜라를 선택하셨습니다");
                    totalMoney = calcMoney(totalMoney, COKE);
                    break;
                case 2 :
                    System.out.println("사이다를 선택하셨습니다");
                    totalMoney = calcMoney(totalMoney, CIDER);
                    break;
                case 3 :
                    System.out.println("환타를 선택하셨습니다");
                    totalMoney = calcMoney(totalMoney, FANTA);
                    break;
                case 4 :
                    System.out.println("물을 선택하셨습니다");
                    totalMoney = calcMoney(totalMoney, WATER);
                    break;
                case 5 :
                    totalMoney += getMoney();
                    break;
                case 6 :
                    System.out.println("\n잔돈" + totalMoney + "원이 반환되었습니다!");
                    return;
                default:
                    System.out.println("번호를 잘못 입력하셨습니다.");
            }
        }
    }
}
