import java.util.Scanner;

class Main{
    public static StringBuilder builder=new StringBuilder();
    static int in;
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        in=scan.nextInt();
        builder.append("어느 한 컴퓨터공학과 학생이 유명한 교수님을 찾아가 물었다.\n");
        self(in);
        System.out.println(builder);
    }

    static void self(int num){
        for(int i=0;i<in-num;i++){
            builder.append("____");
        }
        builder.append("\"재귀함수가 뭔가요?\"\n");
        for(int i=0;i<in-num;i++){
            builder.append("____");
        }
        builder.append("\"잘 들어보게. 옛날옛날 한 산 꼭대기에 이세상 모든 지식을 통달한 선인이 있었어.\n");
        for(int i=0;i<in-num;i++){
            builder.append("____");
        }
        builder.append("마을 사람들은 모두 그 선인에게 수많은 질문을 했고, 모두 지혜롭게 대답해 주었지.\n");
        for(int i=0;i<in-num;i++){
            builder.append("____");
        }
        builder.append("그의 답은 대부분 옳았다고 하네. 그런데 어느 날, 그 선인에게 한 선비가 찾아와서 물었어.\"\n");
        if(num==1) {
            for(int i=0;i<in;i++){
                builder.append("____");
            }
            builder.append("\"재귀함수가 뭔가요?\"\n");
            for(int i=0;i<in;i++){
                builder.append("____");
            }
            builder.append("\"재귀함수는 자기 자신을 호출하는 함수라네\"\n");
            for(int j=0;j<in;j++) {
                for (int i = 0; i < in-j; i++) {
                    builder.append("____");
                }
                builder.append("라고 답변하였지.\n");
            }
            builder.append("라고 답변하였지.\n");
            return;
        }
        self(num-1);
    }
}