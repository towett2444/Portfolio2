public class conditional2 {
    public static void main(String[] args) {
        int a = 10;
        int flag = (a<0)? 0:1;
        if(flag==1){
            System.out.println("Number is positive");
        }
        else{
            System.out.println("Number is negative");
        }
     }
}
