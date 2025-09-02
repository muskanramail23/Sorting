package conditional_statements;

import java.util.Scanner;

public class ifelseif
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter age : ");
        int age = sc.nextInt();
        if(age <=12){
            System.out.println("Child");
        }else if(age > 12 && age < 18){
            System.out.println("Teenager");
        }else{
            System.out.println("Adult");
        }
    }
}
