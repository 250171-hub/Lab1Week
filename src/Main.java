import java.util.Scanner;

public class Main {
    public static void main(String[] args)
    {
//        System.out.printf(" | %s | %-7s | %s| %n ", "Category", "Name", "Bits");
//        System.out.printf("| %s | %s  | %04d| %n ", "Floating","double", 64);
//        System.out.printf("| %s | %-7s | %04d| %n ", "Floating","float", 32);
//        System.out.printf("| %s | %-7s | %04d| %n ", "Integral", "long", 64);
//        System.out.printf("| %s | %-7s | %04d| %n ", "Integral","int", 32);
//        System.out.printf("| %s | %-7s | %04d| %n ", "Integral","char", 16);
//        System.out.printf("| %s | %-7s | %04d| %n ", "Integral","short", 16);
//        System.out.printf("| %s | %-7s | %04d| %n ", "Integral","byte",8);
//        System.out.printf("| %1s  | %s | %04d| %n ", "Boolean","boolean", 1);
        //7
//        Scanner input = new Scanner(System.in);
//        double distance = input.nextDouble();
//        input.nextLine();
//        double miles = input.nextDouble();
//        input.nextLine();
//        double price = input.nextDouble();
//        double totalPrice = (distance / miles) * price;
//        System.out.printf("The price of driving is $%.2f", totalPrice);
        //8
//        Scanner input = new Scanner(System.in);
//        int number = input.nextInt();
//        int total = 0;
//        for(int i = 0; i < 4; i++){
//            total += number % 10;
//            number /= 10;
//        }
//        System.out.printf("Answer is %d" , total);
        //9
       Scanner input = new Scanner(System.in);
       int number1 = input.nextInt();
       input.nextLine();
       int number2 = input.nextInt();
       input.nextLine();
       int number3 = input.nextInt();
       int max = Math.max(number1,number3);
       int finalMax =  Math.max(max, number2);
       int min = Math.min(number1,number3);
       int finalMin =  Math.min(min, number2);
       int middle = number1+number2+number3 - finalMax - finalMin;
       System.out.printf("%d , %d , %d", finalMax, middle, finalMin);
    }
}
