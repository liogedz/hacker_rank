void main() {
    List<List<Integer>> grid = new ArrayList<>(Arrays.asList(new ArrayList<>(Arrays.asList(0,
                    1,
                    0,
                    0)),
            new ArrayList<>(Arrays.asList(0,
                    0,
                    1,
                    0)),
            new ArrayList<>(Arrays.asList(1,
                    0,
                    0,
                    0)),
            new ArrayList<>(Arrays.asList(0,
                    0,
                    0,
                    1))));

    IO.println(Solution.canPlaceSecurityCameras(2,
            grid));
}


public static class Solution {
    public static boolean canPlaceSecurityCameras(int N,
                                                  List<List<Integer>> grid) {
        int size = grid.size();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                int sideWalk = 0;
                int goDown = 0;
                for (int k = j; k < size; k++) {
                    sideWalk += grid.get(i).get(k);
                    if (sideWalk > 1) {
                        return false;
                    }
                    goDown += grid.get(k).get(i);
                    if (goDown > 1) {
                        return false;
                    }

                }
            }
        }
        return true;
    }
}