import java.util.Scanner;

public class AllTasks {

    // Задание 1: Проверка треугольника
    public static void triangle(int a, int b, int c) {
        if (a + b > c && a + c > b && b + c > a) {
            System.out.println("Это треугольник");
        } else {
            System.out.println("Это не треугольник");
        }
    }

    // Задание 2: Расстояние между точками
    public static void distance(double x1, double y1, double x2, double y2) {
        double result = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
        System.out.printf("Расстояние: %.2f%n", result);
    }

    // Задание 3: Возведение в степень (с отрицательной степенью)
    public static void power(double a, int n) {
        if (n == 0) {
            System.out.println("Результат: 1.0000");
            return;
        }

        double result = 1.0;
        int absN = Math.abs(n);

        for (int i = 0; i < absN; i++) {
            result *= a;
        }

        if (n < 0) {
            result = 1.0 / result;
        }

        System.out.printf("Результат: %.4f%n", result);
    }

    // Задание 4: Возведение в степень (рекуррентное)
    public static void powerRecursive(double a, int n) {
        if (n < 0) {
            System.out.println("Ошибка: степень должна быть неотрицательной");
            return;
        }

        double result = 1.0;
        for (int i = 0; i < n; i++) {
            result *= a;
        }
        System.out.printf("Результат: %.4f%n", result);
    }

    // Задание 5: Числа Трибоначчи
    public static void tribonacci(int n) {
        if (n < 0) {
            System.out.println("Ошибка: номер должен быть неотрицательным");
            return;
        }

        if (n == 0 || n == 1) {
            System.out.println("T(" + n + ") = 0");
            return;
        }
        if (n == 2) {
            System.out.println("T(" + n + ") = 1");
            return;
        }

        int t0 = 0, t1 = 0, t2 = 1;
        int result = 0;

        for (int i = 3; i <= n; i++) {
            result = t0 + t1 + t2;
            t0 = t1;
            t1 = t2;
            t2 = result;
        }

        System.out.println("T(" + n + ") = " + result);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Задание 1: Проверка треугольника
        System.out.println("=== ЗАДАНИЕ 1: Проверка треугольника ===");
        System.out.print("Введите сторону a: ");
        int a = scanner.nextInt();
        System.out.print("Введите сторону b: ");
        int b = scanner.nextInt();
        System.out.print("Введите сторону c: ");
        int c = scanner.nextInt();
        triangle(a, b, c);
        System.out.println();

        // Задание 2: Расстояние между точками
        System.out.println("=== ЗАДАНИЕ 2: Расстояние между точками ===");
        System.out.print("Введите x1: ");
        double x1 = scanner.nextDouble();
        System.out.print("Введите y1: ");
        double y1 = scanner.nextDouble();
        System.out.print("Введите x2: ");
        double x2 = scanner.nextDouble();
        System.out.print("Введите y2: ");
        double y2 = scanner.nextDouble();
        distance(x1, y1, x2, y2);
        System.out.println();

        // Задание 3: Возведение в степень (отрицательная степень)
        System.out.println("=== ЗАДАНИЕ 3: Возведение в степень (отрицательная степень) ===");
        System.out.print("Введите основание a: ");
        double base1 = scanner.nextDouble();
        System.out.print("Введите степень n: ");
        int exp1 = scanner.nextInt();
        power(base1, exp1);
        System.out.println();

        // Задание 4: Возведение в степень (рекуррентное)
        System.out.println("=== ЗАДАНИЕ 4: Возведение в степень (рекуррентное) ===");
        System.out.print("Введите основание a: ");
        double base2 = scanner.nextDouble();
        System.out.print("Введите степень n (неотрицательная): ");
        int exp2 = scanner.nextInt();
        powerRecursive(base2, exp2);
        System.out.println();

        // Задание 5: Числа Трибоначчи
        System.out.println("=== ЗАДАНИЕ 5: Числа Трибоначчи ===");
        System.out.print("Введите номер числа Трибоначчи: ");
        int n = scanner.nextInt();
        tribonacci(n);

        scanner.close();
    }
}