package kz.kaznu.abay.firstHomework;
import java.util.Scanner;
//homework on 16.09.2025
public class numberOne {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        greetings();
        checkSign(1,2,3);
        selectColor(sc.nextInt());
        compareNumbers(sc.nextInt(), sc.nextInt());
        addOrSubtractAndPrint(sc.nextInt(), sc.nextInt(), sc.nextBoolean());
    }

    public static void greetings(){
        System.out.print("Hello");
        System.out.print(" World");
        System.out.print(" From");
        System.out.print(" Java");
    }

    public static void checkSign(int a, int b, int c){
        int res = a+b+c;
        if (res>=0){
            System.out.println(" Сумма положительная");
        }
        else {
            System.out.println(" Сумма отрицательна");
        }
    }

    public static void selectColor(int data){
        if (data <= 10){
            System.out.println("Красный");
        }

        if (data > 20){
            System.out.println("Зеленый");
        }

        else {
            System.out.println("Желтый");
        }
    }

    public static void compareNumbers(int a, int b){
        if (a>=b){
            System.out.println("a>=b");
        }
        else {
            System.out.println("a<b");
        }
    }

    public static void addOrSubtractAndPrint(int IV, int delta, boolean inc){
        if (inc == true){
            System.out.println(IV + delta);
        }
        else {
            System.out.println(IV-delta);
        }
    }
}

