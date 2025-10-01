public class Main {
    public int singleNumber(int[] nums) {
        int result = 0;
        for (int num : nums) {
            result ^= num;// Используем свойство XOR:a ^ a = 0; a ^ 0 = a; a ^ b ^ a = (a ^ a) ^ b = 0 ^ b = b
        }

        return result;
    }

    public static void main(String[] args) {
        Main solution = new Main();
        // Тестовые случаи из условия
        int[] test1 = {2, 2, 1};
        int[] test2 = {4, 1, 2, 1, 2};
        int[] test3 = {1};

        System.out.println("Ввод: [2, 2, 1]");
        System.out.println("Вывод: " + solution.singleNumber(test1));

        System.out.println("\nВвод: [4, 1, 2, 1, 2]");
        System.out.println("Вывод: " + solution.singleNumber(test2));

        System.out.println("\nВвод: [1]");
        System.out.println("Вывод: " + solution.singleNumber(test3));


        // Дополнительный тест
        int[] test4 = {7, 3, 5, 3, 7};
        System.out.println("\nВвод: [7, 3, 5, 3, 7]");
        System.out.println("Вывод: " + solution.singleNumber(test4));
    }
}