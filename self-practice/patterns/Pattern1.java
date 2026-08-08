public class Pattern1 {
    public static void main(String[] args) {

        int rows = 5;
        int cols = 5;

        for (int i = 1; i <= rows; i++) {      // outer loop for rows
            for (int j = 1; j <= cols; j++) {  // inner loop for columns
                System.out.print("* ");
            }
            System.out.println(); // move to next line after each row
        }
    }
}