public class Majority_Element_169 {
    // boyer-moore voting algorithm
    static public int majorityElement(int[] nums) {

        int count = 0;
        int elem = 0;
        for (int i = 0; i < nums.length; i++) {
            if (count == 0) {
                elem = nums[i];
                count++;
            } else if (nums[i] == elem) {
                count++;
            } else {
                count--;
            }
        }

        int count1 = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == elem) {
                count1++;
            }
        }

        if (count1 > nums.length / 2) {
            return elem;
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] nums = new int[] { 8, 8, 7, 7, 7 };
        System.out.println(majorityElement(nums));
    }
}
