import java.util.*;

class Main{
    public static void main(String[] args){      
        int a[] = new int[6];
        Random r = new Random();
        StringBuilder sb=new StringBuilder();
		
		for(int i=0; i<6; i++){
			a[i] = r.nextInt(45) + 1;
			for(int j=0; j<i; j++){
				if(a[i] == a[j]){
					i--;
				}
			}
		}

        for(int i:a){
            sb.append(i).append(" ");            
        }
       
        System.out.println(sb);
        
    }
}