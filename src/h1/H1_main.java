package h1;

import java.util.Arrays;

public class H1_main {

    public static void  main(String[] args) {

        int[] a = {1, 2, 3, 5};
        int[] b = {5, 3, 2, 1};

        printArray(a);
        printArray(b);
        System.out.println(isMirrorArray(a, b));

//        for (int j = 0; j < a.length; j++) {
//            System.out.println(a[j]);
//        }



    }

    public static void printArray(int[] c) {
        System.out.println("Array: " + Arrays.toString(c));
        for (int j = 0; j < c.length; j++) {
            System.out.println(c[j]);

        }
    }

        public static boolean isMirrorArray(int[] a, int[] b) {
        int i = 0;
        if (a.length == b.length) {
            while (i < a.length)  {
                if (a[i] == b[b.length - 1 - i]) {
                    i++;
                }
                else {
                    return false;
                }
            }

        }
            else {
                return false;
            }
    return true;

    }
}
