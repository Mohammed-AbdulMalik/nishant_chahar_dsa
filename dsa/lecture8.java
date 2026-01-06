public class lecture8 {
    static void factors(int n){
        int count=0;
        for(int i=1;i*i<=n;i++){
            if(n%i==0){
                if(i != (n/i)){
                    count+=2;
                }
                else{
                    count+=1;
                }
            }

        }
        System.out.println(count);
    }
    static void prime_factors(int n){
        int count=0;
        for(int i=1;i*i<=n;i++){
            if(n%i==0){
                if(i != (n/i)){
                    count+=2;
                }
                else{
                    count+=1;
                }
            }

        }
        if(count==2){
            System.out.println("The number is a prime");
        }
        else{
            System.out.println("The number is not a prime");
        }

    }


    static void pms(int n){
        int sum =0;
        int product=1;
        while(n>0){
            int last_digit=n%10;
            sum+=last_digit;
            product*=last_digit;
            n=n/10;

        }
        System.out.println(product-sum);


    }


    static void sqrt(int n){
        int sqrt=1;
        if(n>0){

            for(int i=1; i*i<=n; i++){
                sqrt=i;
            }
        }
        System.out.println(sqrt);
    }
    public static void main(String args[]){
        factors(6);
        prime_factors(16);
        pms(234);
        sqrt(24);
    }
}
