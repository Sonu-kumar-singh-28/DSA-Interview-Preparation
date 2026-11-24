package arrayQuestion;

public class Main {
    public static void main(String[] args){

        int n=10;

//        // new Logic Without Modulus
//        if((n/2) * 2 == n){
//            System.out.println("Even "+ n);
//        }else{
//            System.out.println("Odd "+ n);
//        }



        boolean isPrime = true;
        for(int i=2; i<n; i++){
            if(n<=1){
                isPrime = false;
            }else if(n% i==0){
                isPrime = false;
            }
        }

        if(isPrime){
            System.out.println(n+" Is the Prime Number");
        }else{
            System.out.println(n+"Not The Prime Number");
        }
    }
}
