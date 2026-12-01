import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int a=sc.nextInt();
        int sum=0;
        int temp=a;
        for(int i=1;i<=a;a=a/10){
            int digit=a%10;
            sum=sum*10+digit;
           
        }
         if(a<0){
                System.out.print("NO");
            }else if(temp==sum){
                System.out.print("YES");
            }else{
                System.out.print("NO");
            }
          
    }
}
