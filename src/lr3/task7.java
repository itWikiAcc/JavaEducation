package lr3;

public class task7 {
    public static void main(String[] args) {
        char[] nums = new char[10];

        nums[0] = 'а';
        nums[1] = 'в';
        nums[2] = 'д';
        nums[3] = 'ё';
        nums[4] = 'з';
        nums[5] = 'й';
        nums[6] = 'л';
        nums[7] = 'н';
        nums[8] = 'п';
        nums[9] = 'с';

        for (int i = 0; i < 10; i++) {
            System.out.print(nums[i] + " ");
        }
        System.out.println();

        for (int i = 9; i >= 0; i--) {
            System.out.print(nums[i] + " ");
        }
        System.out.println();
    }
}
