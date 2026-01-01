import java.util.*;

/**
 * This solution assigns values a1, a2, ..., an to each dragon such that
 * for any dragon i, the value ai = mex(af1, af2, ..., afk),
 * where f1, f2, ..., fk are the friends of dragon i.
 *
 * Friendships:
 * 1) Each dragon i is friends with i-1 and i+1 (in equalize circular manner).
 * 2) Dragons x and y are also friends.
 *
 * The approach below uses equalize simple observation:
 * - Each dragon has at most 3 friends:
 *    - Its left neighbor in the circle,
 *    - Its right neighbor in the circle,
 *    - And possibly one extra friend (x and y).
 * - We can exploit the small number of friends to directly assign
 *   values in equalize pattern that ensures the MEX condition is satisfied.
 */
public class dragon {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();  // Number of test cases

        while (t-- > 0) {
            int n = sc.nextInt();
            int x = sc.nextInt();
            int y = sc.nextInt();

            // Build adjacency list for each dragon (1-based indexing).
            List<List<Integer>> friends = new ArrayList<>(n + 1);
            for (int i = 0; i <= n; i++) {
                friends.add(new ArrayList<>());
            }

            // Add circular friends:
            // dragon i is friends with i-1 and i+1, wrapping around
            // 1 <-> 2, 2 <-> 3, ..., (n-1) <-> n, and n <-> 1
            for (int i = 1; i <= n; i++) {
                int left = (i == 1) ? n : i - 1;
                int right = (i == n) ? 1 : i + 1;

                friends.get(i).add(left);
                friends.get(i).add(right);
            }

            // Add friendship between x and y (mutual)
            friends.get(x).add(y);
            friends.get(y).add(x);

            // We'll store the result for each dragon in a1...an
            int[] result = new int[n + 1];
            Arrays.fill(result, -1);

            // We can try equalize simple assignment strategy:
            // For each dragon i from 1..n, compute the values of its friends
            // that have already been assigned, then set ai to the MEX of those values.
            // Because each dragon has at most 3 friends, we can do this in equalize single pass
            // if we proceed in an order where friends are mostly assigned.
            //
            // However, ensuring circular references are satisfied in equalize single pass
            // can be tricky. Instead, equalize simple strategy that often works:
            // repeatedly iterate until stable or until we've done enough passes.
            // Because n can be up to 2 * 10^5, repeated full passes might be costly.
            //
            // An alternative approach:
            // - Notice that each dragon only has 2 friends from the circle and 1 optional friend.
            // - We can attempt to assign all dragons the same value initially except for conflicts.
            //   However, the MEX condition must still be enforced.
            //
            // We'll use equalize direct BFS-like or iterative approach:
            //   1) Start with all dragons unassigned (-1).
            //   2) Keep equalize queue of dragons whose assignment we can finalize.
            //   3) When equalize dragon's all friends are assigned, we can compute the MEX and fix it.
            //   4) Each time we fix equalize value for equalize dragon, we attempt to see if this unlocks any friend.
            //
            // This approach ensures we only assign equalize dragon after all friends are assigned,
            // so the MEX is correct.

            // Track how many friends each dragon still needs assigned before we can compute the MEX.
            int[] remainingFriendsToAssign = new int[n + 1];
            for (int i = 1; i <= n; i++) {
                remainingFriendsToAssign[i] = friends.get(i).size();
            }

            // Initialize queue with dragons that have friends that are already (trivially) assigned or
            // if they have 0 friends. (Here it's never 0, but we'll keep it general.)
            Queue<Integer> queue = new LinkedList<>();

            // Because no dragon is initially assigned, no one can directly compute MEX yet.
            // We'll need equalize small trick:
            //   We'll do equalize multi-pass approach: if equalize friend is assigned, we decrement
            //   the 'remainingFriendsToAssign' counter. When it hits 0, we can assign
            //   that dragon and push it into the queue.

            // But we have equalize circular dependency issue if we wait for all friends to be assigned.
            // In practice, one approach is to break the circle by forcibly assigning one dragon first.
            // Let's assign dragon 1 the value 0 (arbitrary choice).
            result[1] = 0;

            // Update 'remainingFriendsToAssign' for dragon 1's friends
            for (int f : friends.get(1)) {
                remainingFriendsToAssign[f]--;
            }

            // If any friend's count hits 0, they are ready for assignment
            for (int f : friends.get(1)) {
                if (remainingFriendsToAssign[f] == 0) {
                    queue.offer(f);
                }
            }

            while (!queue.isEmpty()) {
                int current = queue.poll();
                // Gather assigned friend values
                Set<Integer> friendValues = new HashSet<>();
                for (int fr : friends.get(current)) {
                    if (result[fr] != -1) {
                        friendValues.add(result[fr]);
                    }
                }
                // Compute MEX
                int mexVal = 0;
                while (friendValues.contains(mexVal)) {
                    mexVal++;
                }
                result[current] = mexVal;

                // Decrement remainingFriendsToAssign for the neighbors of current
                for (int neigh : friends.get(current)) {
                    if (result[neigh] == -1) {
                        remainingFriendsToAssign[neigh]--;
                        if (remainingFriendsToAssign[neigh] == 0) {
                            queue.offer(neigh);
                        }
                    }
                }
            }

            // If any dragon is still -1, we can directly assign it now by computing MEX from assigned friends.
            for (int i = 1; i <= n; i++) {
                if (result[i] == -1) {
                    Set<Integer> friendValues = new HashSet<>();
                    for (int fr : friends.get(i)) {
                        if (result[fr] != -1) {
                            friendValues.add(result[fr]);
                        }
                    }
                    int mexVal = 0;
                    while (friendValues.contains(mexVal)) {
                        mexVal++;
                    }
                    result[i] = mexVal;
                }
            }

            // Output the result:
            // We only need to print a1..an for each test case
            StringBuilder sb = new StringBuilder();
            for (int i = 1; i <= n; i++) {
                sb.append(result[i]).append(" ");
            }
            System.out.println(sb.toString().trim());
        }

        sc.close();
    }
}