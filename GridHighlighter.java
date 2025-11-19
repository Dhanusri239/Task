import java.util.*;

public class GridHighlighter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        int n = 0;
        while (true) {
            System.out.print("Enter array size (for NxN array): ");
            String s = sc.nextLine();
            try {
                n = Integer.parseInt(s);
                if (n > 0) break;
            } catch (Exception e) {
            }
            System.out.println("Invalid size. Try again.");
        }

        int[][] a = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = (r.nextInt(10) + 1) * 2; // even 2–20
            }
        }
        System.out.println("\nGenerated 2D array:");
        printGrid(a, -1);

        int x = 0;
        while (true) {
            System.out.print("\nEnter a number to highlight (even number 2-20): ");
            String s = sc.nextLine();
            try {
                x = Integer.parseInt(s);
                if (x >= 2 && x <= 20 && x % 2 == 0) break;
            } catch (Exception e) {
            }
            System.out.println("Invalid number. Try again.");
        }

        System.out.println("\nArray with " + x + " highlighted:");
        int c = printGrid(a, x);

        System.out.println("\nNumber " + x + " appeared " + c + " time(s)");
    }

  import java.util.*;

public class GridHighlighter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        int n = 0;

    
        while (true) {
            System.out.print("Enter array size (for NxN array): ");
            String s = sc.nextLine();
            try {
                n = Integer.parseInt(s);
                if (n > 0) break;
            } catch (Exception e) {
            }
            System.out.println("Invalid size. Try again.");
        }

        int[][] a = new int[n][n];

    
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = (r.nextInt(10) + 1) * 2; // even 2–20
            }
        }

  
        System.out.println("\nGenerated 2D array:");
        printGrid(a, -1);

        int x = 0;

    
        while (true) {
            System.out.print("\nEnter a number to highlight (even number 2-20): ");
            String s = sc.nextLine();
            try {
                x = Integer.parseInt(s);
                if (x >= 2 && x <= 20 && x % 2 == 0) break;
            } catch (Exception e) {
            }
            System.out.println("Invalid number. Try again.");
        }

        System.out.println("\nArray with " + x + " highlighted:");
        int c = printGrid(a, x);

        System.out.println("\nNumber " + x + " appeared " + c + " time(s)");
    }


    static int printGrid(int[][] a, int h) {
        int n = a.length;
        int cnt = 0;

  
        System.out.print("   ");
        for (int i = 0; i < n; i++) {
            System.out.printf(" %02d ", i);
        }
        System.out.println();

        for (int i = 0; i < n; i++) {
            System.out.printf("%02d ", i);
            for (int j = 0; j < n; j++) {
                int v = a[i][j];
                if (v == h) {
                    System.out.printf("|[%02d]|", v);
                    cnt++;
                } else {
                    System.out.printf("| %02d |", v);
                }
            }
            System.out.println();
        }
        return cnt;
    }
    static int printGrid(int[][] a, int h) {
        int n = a.length;
        int cnt = 0;

        System.out.print("   ");
        for (int i = 0; i < n; i++) {
            System.out.printf(" %02d ", i);
        }
        System.out.println();

        for (int i = 0; i < n; i++) {
            System.out.printf("%02d ", i);
            for (int j = 0; j < n; j++) {
                int v = a[i][j];
                if (v == h) {
                    System.out.printf("|[%02d]|", v);
                    cnt++;
                } else {
                    System.out.printf("| %02d |", v);
                }
            }
            System.out.println();
        }
        return cnt;
    }
}
