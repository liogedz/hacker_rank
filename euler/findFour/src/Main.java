void main() throws IOException {
    List<List<Integer>> grid = new ArrayList<>();

    try (BufferedReader br = new BufferedReader(new FileReader("src/data.txt"))) {
        String line;
        while ((line = br.readLine()) != null) {
            List<Integer> row = new ArrayList<>();
            for (String num : line.trim().split("\\s+")) {
                if (!num.isEmpty()) row.add(Integer.parseInt(num));
            }
            if (!row.isEmpty()) grid.add(row);
        }
    }
    Solution.solution(grid);
}

public static class Solution {
    public static void solution(List<List<Integer>> grid) {
        int size = grid.size();
        int block = 4;
        int maxValue = 0;

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size - block + 1; j++) {
                int goSide = 1;
                int goDown = 1;
                for (int k = j; k < j + block; k++) {

                    goSide *= grid.get(i).get(k);
                    goDown *= grid.get(k).get(i);

                    if (goSide > maxValue) {
                        maxValue = goSide;
                    }
                    if (goDown > maxValue) {
                        maxValue = goDown;
                    }
                }
            }
        }

        for (int i = 0; i < size - block + 1; i++) {
            for (int j = 0; j < size - block + 1; j++) {
                int goMainDiagonal = 1;
                int goBackDiagonal = 1;

                for (int k = 0; k < block; k++) {
                   
                    goMainDiagonal *= grid.get(i + k).get(j + k);
                    goBackDiagonal *= grid.get(i + k).get(j + block - 1 - k);
                    if (goMainDiagonal > maxValue) {
                        maxValue = goMainDiagonal;
                    }
                    if (goBackDiagonal > maxValue) {
                        maxValue = goBackDiagonal;
                    }
                }
            }
        }

        System.out.println(maxValue);
    }
}