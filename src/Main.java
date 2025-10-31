import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ввод трёх чисел типа int x, y, z
        System.out.println("Введите три числа по очереди (x y z):");
        int x = sc.nextInt();
        int y = sc.nextInt();
        int z = sc.nextInt();

        //Считаем среднее арифметическое
        int average = (x + y + z) / 3;
        System.out.println("Среднее арифметическое: " + average);

        // Делим среднее на 2 и округляем в меньшую сторону
        double half = average / 2.0;
        long floored = (long) Math.floor(half);
        System.out.println("Деление среднего на 2, округление вниз: " + floored);

        // Если полученное число больше 3, вывести успех
        if (floored > 3) {
            System.out.println("Программа выполнена корректно");
        }
        sc.close();
    }
}