import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a=sc.nextInt();
        int temp=a;
        int dig=0;
        for(int i=1;a>0;i++){
            int sp=a%10;
            dig+=sp*sp*sp;
            a=a/10;
            
        }if(temp==dig){
            System.out.print("YES");
        }else{
            System.out.print("NO");
        }
    }
}
