import java.util.HashMap;
import java.util.Map;

public class FindCenterofStarGraph_1791 {

    static public int findCenter(int[][] edges) {
        // very slow
        // HashMap<Integer, Integer> mp = new HashMap<>();
        // if (edges.length <= 0) {
        // return 0;
        // }
        // for (int i = 0; i < edges.length; i++) {
        // for (int j = 0; j < edges[i].length; j++) {
        // if (mp.containsKey(edges[i][j])) {
        // mp.put(edges[i][j], mp.getOrDefault(edges[i][j], 0) + 1);
        // } else {
        // mp.put(edges[i][j], 1);
        // }
        // }
        // }
        // int result = 0;
        // for (Map.Entry<Integer, Integer> elem : mp.entrySet()) {
        // System.out.println(elem.getKey() + " : " + elem.getValue());
        // if (elem.getValue() == (mp.size() - 1)) {
        // result = elem.getKey();
        // }
        // }
        // return result;


        // better
        int[] a = edges[0]; 
        int[] b = edges[1];

        if (a[0] == b[0] || a[0] == b[1]) {
            return a[0];
        } else {
            return a[1];
        }
    }

    public static void main(String[] args) {
        int[][] edges = new int[][] { { 1, 2 }, { 2, 3 }, { 4, 2 } };

        System.out.println(findCenter(edges));
    }
}
