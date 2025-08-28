public class Main {
    public static void main(String[] args) {

        for(int i =1 ; i<=10; 1++)
            if(1% 3 == 0 && 1 % 5 ==0){
                System.out.println("FRIZZBUZZ");
            }else if (1 % 3 ==0){
                System.out.println("FRIZZ");
            }else if (i % 5 == 0){
                System.out.println("BUZZ");
            }else{
                System.out.println(i);
            }
    }
}