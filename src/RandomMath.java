import java.util.Random;
public class RandomMath {
    public static void main(String[] args) {
        Random random = new Random();

        int x = random.nextInt(6)+1;
        System.out.println(x);

        boolean b = random.nextBoolean();
        System.out.println(b);
        double y = random.nextDouble();
        System.out.println(y);
    }
}
