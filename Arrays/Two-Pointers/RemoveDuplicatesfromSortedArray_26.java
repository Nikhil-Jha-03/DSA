public class RemoveDuplicatesfromSortedArray_26 {

    static public int removeDuplicates(int[] nums) {
        if (nums.length == 0)
            return 0;

        int i = 1;

        for (int j = i; j < nums.length; j++) {
            if (nums[j] != nums[i - 1]) {
                nums[i] = nums[j];
                i++;
            }
        }
        return i;
    }

    public static void main(String[] args) {

        int[] nums = new int[] { 0, 0, 1, 1, 1, 2, 2, 3, 3, 4 };
        System.out.println(removeDuplicates(nums));
    }
}
