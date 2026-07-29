import java.util.Scanner;

public class PalindromeNumber {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        int num= sc.nextInt();
        int actual = num;
        int res = 0;
        while(num > 0){
            int rem = num%10;;
            res = (res*10) + rem;
            num /= 10;
        }
        if(actual == res)
            System.out.println("Number is palindrome");
        else
            System.out.println("Number is not a palindrome");
    }
}
