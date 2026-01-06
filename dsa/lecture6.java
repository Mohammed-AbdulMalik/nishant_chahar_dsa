import java.util.*;

public class lecture6 {

    public static void main(String args[]){
//                problem 1
                /*
                Scanner sc = new Scanner(System.in);
                int n=sc.nextInt();
                int nos=1;
                int nop=n/2;
                for(int i=1;i<=n;i++){
                    for(int j=1;j<=nop;j++){
                        System.out.print(" ");
                    }
                    for(int z=1;z<=nos;z++){
                        System.out.print("*");
                    }
                    if(i<=n/2){
                        nop--;
                        nos+=2;
                    }
                    else{
                        nop++;
                        nos-=2;
                    }
                    System.out.println();
                }

                */
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int nos=(n/2)+1;
        int nop=1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=nos;j++){
                System.out.print("*");
            }
            for(int k=1;k<=nop;k++){
                System.out.print(" ");
            }
            for(int j=1;j<=nos;j++){
                System.out.print("*");
            }
            if(i<=n/2){
                nop+=2;
                nos-=1;
            }
            else{
                nos+=1;
                nop-=2;
            }

            System.out.println();
        }





    }
}
