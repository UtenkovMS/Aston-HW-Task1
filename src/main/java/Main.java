import java.util.Arrays;

public class Main {

    public static int summ(int a, int b) {

        int summ = a + b;

        return summ;
    }

    public static int subtraction(int a, int b) {

        int subtraction = a - b;

        return subtraction;
    }

    public static int multiplication(int a, int b) {

        int multiplication = a * b;

        return multiplication;
    }

    public static int division(int a, int b) {

        int division = a / b;

        return division;
    }

    public static int comparisonBigNumbers(int a, int b) {

        int result;

        if (a > b) {
            result = a;
        } else {
            result = b;
        }

        return result;
    }

    public static int comparisonLittleNumbers(int a, int b) {

        int result;

        if (a < b) {
            result = a;
        } else {
            result = b;
        }

        return result;
    }

    public static String identityNumbers(String firstName, String twoName) {

        String result = "Строки идентичны";
        String notResult = "Строки неидентичны";

        if (firstName == twoName) {
            return result;
        } else {
            return notResult;
        }
    }

    // evenNumbers - четные числа
    public static int[] evenNumbers(int[] array) {

        // Счетчтик четных чисел
        int indexA = 0;

        for (int number : array) {
            if (number % 2 == 0) {
                indexA++; // Увеличиваем счётчик на каждое четное число
            }
        }

        // Создаем пустой массив
        int[] result = new int[indexA];

        int indexB = 0; // индекс первого числа исходного массива
        for (int number : array) {
            if (number % 2 == 0) { //число из исходного массива делим на 2, если остаток 0,
                result[indexB] = number; // то индексу присваиваем значение числа из исходного массива
                indexB++; // счетчик, производит переход к следующему индексу
            }
        }
       return result;
    }


    public static void main(String[] args) {

        int sum = summ(1, 2);
        int subtraction = subtraction(5, 3);
        int multiplication = multiplication(15, 10);
        int division = division(9, 3);
        int big = comparisonBigNumbers(13, 26);
        int little = comparisonLittleNumbers(58, 67);
        String identity1 = identityNumbers("Николай", "Петр");
        String identity2 = identityNumbers("Севостьянов", "Севостьянов");
        int[] numbers = {12, 5, 8, 7, 5, 3, 6, 24, 11, 16, 19};

        System.out.println("1. Результат суммирования: " + sum);
        System.out.println("2. Результат вычисления: " + subtraction);
        System.out.println("3. Результат умножения: " + multiplication);
        System.out.println("4. Результат деления: " + division);
        System.out.println("5. Большее число: " + big);
        System.out.println("6. Меньшее число: " + little);
        System.out.println("7. Сравнение имен: " + identity1);
        System.out.println("8. Сравнение фамилий: " + identity2);
        System.out.println("9. Четные числа массива: " + Arrays.toString(evenNumbers(numbers)));
    }
}



