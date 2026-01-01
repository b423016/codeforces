import java.util.*;

class stalin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            ArrayList<Integer> list = new ArrayList<>();
            list.add(0);
            for (int i = 1; i <= n; ++i) {
                int x = sc.nextInt();
                list.add(x);
            }
            System.out.println(array(list, n));
        }
        sc.close();
    }

    public static int array(ArrayList<Integer> list, int n) {
        int max1 = 0, max2 = 0;
        int[] arr = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            arr[i] = i;
        }

        ArrayList<Integer> list1 = new ArrayList<>(list);
        for (int i = 1; i <= n; ++i) {
            if (list1.get(i) == arr[i]) {
                list1.addAll(Collections.nCopies(i - 1, 0));
                max1 = Math.max(list1.size(), max1);
            }
        }

        ArrayList<Integer> list2 = new ArrayList<>(list);
        for (int i = n; i >= 1; --i) {
            if (list2.get(i) == arr[i]) {
                list2.addAll(Collections.nCopies(i - 1, 0));
                max2 = Math.max(list2.size(), max2);
            }
        }

        return Math.max(max1, max2);
    }
}
/*
*
4
5
2 4 6 2 5
5
5 4 4 5 1
4
6 8 2 3
1
1

* */
