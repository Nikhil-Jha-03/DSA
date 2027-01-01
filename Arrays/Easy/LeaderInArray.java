import java.util.ArrayList;
import java.util.List;

public class LeaderInArray {

    static public List<Integer> ArrayLeader(int[] nums) {

        int larger = nums[nums.length - 1];
        List<Integer> arr = new ArrayList<>();

        arr.add(larger);

        for (int i = nums.length-1; i > 0; i--) {
            if (nums[i] > larger) {
                arr.add(nums[i]);
                larger = nums[i];
            }
        }

        return arr.reversed();
    }

    public static void main(String[] args) {
        int[] nums = {10,22,12,3,0,6};
        System.out.println(ArrayLeader(nums));
    }

}
