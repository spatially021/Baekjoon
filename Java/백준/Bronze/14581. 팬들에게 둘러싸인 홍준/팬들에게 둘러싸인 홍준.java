import java.util.Scanner;


class Main{
    public static void main(String[] args){
    Scanner scan=new Scanner(System.in);
    String name=scan.next();
    scan.close();
    StringBuilder sb=new StringBuilder();
    for(int i=0;i<3;i++){
        sb.append(":fan:");
    }
    sb.append("\n");
    sb.append(":fan:").append(":").append(name).append(":").append(":fan:\n");
    for(int i=0;i<3;i++){
        sb.append(":fan:");
    }
    System.out.println(sb);
    }
}