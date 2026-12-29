import java.util.Scanner;

public class K_member_management {
//    public final int LITE = 10, BASIC = 20, PRIMIUM = 30;
//    전역변수
    static int totalCount = 0;
    static int memberCount = 0;
    public static int printPricePlan(){
        Scanner sc = new Scanner(System.in);
        System.out.println("[요금제를 선택하세요]\n" + "[1]Lite : 10명 [2]Basic : 20명 [3]Premium : 30명");

        return sc.nextInt();

    }

    public static int printMenu(){
        Scanner sc = new Scanner(System.in);
        System.out.printf("[수행할 업무를 선택하세요 - 현재 회원수 : %s/20]\n" +
                "[1]회원추가 [2]회원조회(메일) [3]회원조회(이름)\n" +
                "[4]회원전체조회 [5]회원정보 수정 [6]회원삭제\n" +
                "[7]프로그램 종료", memberCount);
        return sc.nextInt();
    }


    // 회원 추가
    public static void addMenu(String[][] members){
        if(memberCount >= totalCount){
            System.out.println("회원이 꽉 찼습니다.");
        }

        Scanner sc = new Scanner(System.in);

        System.out.println("이름을 입력해 주세요.");
        String name = sc.nextLine();
        System.out.println("이메일을 입력해 주세요.");
        String email = sc.nextLine();

        if(checkEmail(members, email)){
            System.out.println("이미 존재하는 회원입니다.");
            return;
        }

        System.out.println("전화번호를 입력해 주세요.");
        String phone = sc.nextLine();


        members[memberCount][0] = name;
        members[memberCount][1] = email;
        members[memberCount][2] = phone;

        memberCount++;

    }

    public static boolean checkEmail(String[][] members, String email) {
        for (int i = 0; i < members.length; i++) {
            if (email.equals(members[i][1])) return true;
        }
        return false;
    }

    //회원 전체 조회
    public static String[][] selectAll(String[][] members){
        if(memberCount == 0){
            System.out.println("저장된 회원이 없습니다.");
        }
        for(int i = 0; i < memberCount; i++){
           System.out.printf("[이름]%s .[이메일]%s [전화번호]%s\n", members[i][0],  members[i][1],  members[i][2]);
        }

        return members;
    }

    public static void selectByEmail(String[][] members){
        System.out.println("확인할 이메일을 선택해 주세요.");
        Scanner sc = new Scanner(System.in);
        String checkEmail = sc.nextLine();

        for(int i = 0; i< memberCount; i++){
            if(checkEmail.equals(members[i][1])){
                System.out.printf("[이름]%s  [이메일]%s  [전화번호]%s\n", members[i][0], members[i][1], members[i][2]);
                return;
            }
        }
        System.out.println("해당 사용자가 없습니다.");

    }

    public static void selectByName(String[][] members){
        System.out.println("확인할 이름을 선택해 주세요.");
        Scanner sc = new Scanner(System.in);
        String checkName = sc.nextLine();

        for(int i = 0; i< memberCount; i++){
            if(checkName.equals(members[i][0])){
                System.out.printf("[이름]%s  [이메일]%s  [전화번호]%s\n", members[i][0], members[i][1], members[i][2]);
                return;
            }
        }
        System.out.println("해당 사용자가 없습니다.");

    }

    public static void updateMember(String[][] members){
        System.out.println("수정할 이메일을 입력해 주세요.");
        Scanner sc = new Scanner(System.in);
        String email = sc.nextLine();

        int idx = -1;
        for(int i = 0; i < memberCount; i++){
            if(email.equals(members[i][1])){
                idx = i;
                break;
            }
        }

        if(idx == -1){
            System.out.println("찾으시는 회원이 없습니다,");
            return;
        }


        System.out.println("수정할 이름을 입력해 주세요");
        String newName = sc.nextLine();
        System.out.println("수정할 이메일을 입력해 주세요");
        String newEmail = sc.nextLine();
        System.out.println("수정할 전화번호를 입력해 주세요");
        String newPhone = sc.nextLine();

        members[idx][0] = newName;
        members[idx][1] = newEmail;
        members[idx][2] = newPhone;

        System.out.printf("[이름]%s  [이메일]%s  [전화번호]%s\n", members[idx][0], members[idx][1], members[idx][2]);
        return;
    }
    
    public static void delectMemberByEmail(String[][] members){
        Scanner sc = new Scanner(System.in);
        System.out.println("삭제할 이메일을 입력해 주세요.");

        String email = sc.nextLine();

        int idx = -1;
        for(int i = 0; i < memberCount; i++){
            if(email.equals(members[i][1])){
                idx = i;
                break;
            }
        }

        if(idx == -1){
            System.out.println("찾으시는 회원이 없습니다,");
            return;
        }

        for(int i = idx; i < memberCount; i++){
            for(int j = 0; j < members[i].length; j++){
                members[i+1][j] = members[i][j];

            }

        }
        members[memberCount-1][0] = null;
        members[memberCount-1][1] = null;
        members[memberCount-1][2] = null;

        memberCount--;

        return;
        
    }

    public static void main(String[] args) {
        int plan = printPricePlan();
        totalCount = plan * 10;
        String[][] members = new String[totalCount][3];

        while(true){
            int memu = printMenu();

            switch (memu){
                case 1:
                    addMenu(members);
                    break;
                case 2:
                    selectByEmail(members);
                    break;
                case 3:
                    selectByName(members);
                    break;
                case 4:
                    selectAll(members);
                    break;
                case 5:
                    updateMember(members);
                    break;
                case 6:
                    delectMemberByEmail(members);
                    break;
                case 7:
                    System.out.println("이용해 주셔서 감사합니다.");
                    return;
                default:
                    System.out.println("잘 못 누르셨습니다.");
            }
        }

    }
}
