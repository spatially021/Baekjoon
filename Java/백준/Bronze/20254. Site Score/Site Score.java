import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int UR=scan.nextInt(),TR=scan.nextInt(),UO=scan.nextInt(),TO=scan.nextInt();
        scan.close();
        System.out.println(56*UR+24*TR+14*UO+6*TO);
        
    }
}