public class RabbitProblem {

    public static int rabbits(int month) {

        if (month == 1 || month == 2) {
            return 1;
        }

        return rabbits(month - 1) + rabbits(month - 2);
    }

    public static void main(String[] args) {

        int months = 12;

        for (int i = 1; i <= months; i++) {
            System.out.println("Month " + i + ": " + rabbits(i) + " pairs");
        }
    }
}