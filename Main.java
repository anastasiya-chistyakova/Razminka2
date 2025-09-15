public class Main {
    public static void main(String[] args) {
        int[] ran = new int[1000];
        java.util.Random rand = new java.util.Random();

        for (int i = 0; i < ran.length; i++) {
            ran[i] = rand.nextInt(10001);
        }

        int maxR = -1;
        int maxDiv14 = -1;    // Максимальный элемент, делящийся на 14
        int maxDiv7 = -1;     // Максимальный элемент, делящийся на 7
        int maxDiv2 = -1;     // Максимальный элемент, делящийся на 2
        int maxOverall = -1;  // Общий максимум среди элементов

        for (int num : ran) {
            if (num > maxOverall) {
                maxOverall = num;
            }
            // Обновляем максимум среди чисел, делящихся на 14
            if (num % 14 == 0 && num > maxDiv14) {
                maxDiv14 = num;
            }
            // Обновляем максимум среди чисел, делящихся на 7
            if (num % 7 == 0 && num > maxDiv7) {
                maxDiv7 = num;
            }
            // Обновляем максимум среди чисел, делящихся на 2
            if (num % 2 == 0 && num > maxDiv2) {
                maxDiv2 = num;
            }
            // число, делящееся на 14, с любым другим
            if (maxDiv14 != -1 && maxDiv14 != num) {
                int product = maxDiv14 * num;
                if (product % 14 == 0 && product > maxR && maxDiv14 != num) {
                    maxR = product;
                }
            }
            // число, делящееся на 7, с числом, делящимсяся на 2
            if (maxDiv7 != -1 && maxDiv2 != -1) {
                int product = maxDiv7 * maxDiv2;
                if (product % 14 == 0 && product > maxR) {
                    maxR = product;
                }
            }
        }

        System.out.println(maxR);
    }
}