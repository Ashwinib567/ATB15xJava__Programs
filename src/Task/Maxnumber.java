package Task;

public class Maxnumber {
    public static void main(String[] args){

        int n1 = 2;
        int n2 = 99;
        int n3 = -11;

        int max = (n1 > n2?(n1 > n3? n1:n3):(n2>n3? n2:n3));

        System.out.println("MAX OUT OF THREE is "+ max);
    }
}
