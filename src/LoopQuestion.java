public class LoopQuestion {
    static void main() {
        char[][] names = {{'d', 'e', 'e', 'p', 't', 'i'},
                {'s', 'a', 'n', 'd', 'y', 'a'},
                {'s', 'a', 'n', 'd', 'y'}};
        int[][] nums = {{1, 2, 3, 4, 5,},
                {6, 7, 8},
                {9}};
    /*Outer loop: main_array.length (matrix.length)
    Inner loop: main_array[row].length-6,6,5
     */
        for (int r = 0; r < names.length; r++) {
            for (int c = 0; c < names[r].length; c++) {
                System.out.print(names[r][c] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }
}
