import org.testng.annotations.Test;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.testng.AssertJUnit.*;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}
class MyQueue {
    Deque<Integer> input;
    Deque<Integer> output;

    public MyQueue() {
        input = new ArrayDeque<>();
        output = new ArrayDeque<>();
    }

    public void push(int x) {
        input.push(x);
    }

    public int pop() {
        peek();
        return output.pop();
    }

    public int peek() {
        if(output.isEmpty()){
            while(!input.isEmpty()) {
                output.push(input.pop());
            }
        }
        return output.peek();
    }

    public boolean empty() {
        return input.isEmpty() && output.isEmpty();
    }
}
class ListNode {
      int val;
      ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }
class MyStack {
    Queue<Integer> q1;
    Queue<Integer> q2;

    public MyStack() {
        q1 = new ArrayDeque<>();
        q2 = new ArrayDeque<>();
    }

    public void push(int x) {
        q2.offer(x);
        while(!q1.isEmpty()){
            q2.offer(q1.poll());
        }
        Queue<Integer> temp = q1;
        q1 = q2;
        q2 = temp;
    }

    public int pop() {
        return q1.poll();
    }

    public int top() {
        return q1.peek();
    }

    public boolean empty() {
        return q1.isEmpty();
    }
}

public class Main {
    public static boolean containsNearbyDuplicate(int[] nums, int k) {
        if (nums.length <= k) {
            HashSet<Integer> set = new HashSet<>();
            for (int i = 0; i < nums.length; i++) {
                if (!set.add(nums[i])) {
                    return true;
                }
            }
        } else {
            HashMap<Integer, Integer> set = new HashMap<>();
            for (int i = 0; i < nums.length - k; i++) {
                if (i == 0) {
                    set.put(nums[i], i);
                    for (int j = i + 1; j <= i + k; j++) {
                        if (set.containsKey(nums[j])) {
                            return true;
                        } else {
                            set.put(nums[j], j);
                        }
                    }
                } else {
                    if (set.containsKey(nums[i + k])) {
                        return true;
                    } else {
                        set.put(nums[i + k], i + k);
                    }
                }
                set.remove(nums[i], i);
            }
        }
        return false;
    }

    public static int[] intersection(int[] nums1, int[] nums2) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int n : nums1) {
            int count = 0;
            if (map.get(n) != null) count = map.get(n);
            map.put(n, count + 1);
        }
        ArrayList<Integer> arr = new ArrayList<>();
        for (int n : nums2) {
            if (map.containsKey(n) && map.get(n) > 0) {
                map.put(n, (map.get(n)) - 1);
                arr.add(n);
            }
        }
        int[] res = new int[arr.size()];
        for (int i = 0; i < res.length; i++) {
            res[i] = arr.get(i);
        }
        return res;
    }

    public static boolean wordPattern(String pattern, String s) {
        HashMap<Character, String> map = new HashMap<>();
        String[] arr = s.split(" ");
        if (pattern.length() != arr.length) return false;
        for (int i = 0; i < pattern.length(); i++) {
            if (map.containsKey(pattern.charAt(i)) && map.get(pattern.charAt(i)).equals(arr[i]))
                continue;
            else if (!map.containsKey(pattern.charAt(i)) && !map.containsValue(arr[i]))
                map.put(pattern.charAt(i), arr[i]);
            else return false;
        }
        return true;
    }

    public static boolean isValid(String s) {
        if (s.length() % 2 == 1) return false;
        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ')' && !stack.isEmpty()) {
                if (stack.pop() != '(') return false;
            } else if (s.charAt(i) == ']' && !stack.isEmpty()) {
                if (stack.pop() != '[') return false;
            } else if (s.charAt(i) == '}' && !stack.isEmpty()) {
                if (stack.pop() != '{') return false;
            } else stack.push(s.charAt(i));
        }
        if (!stack.isEmpty()) return false;
        return true;
    }

    public static boolean isValid2(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char ch : s.toCharArray()) {
            if (ch == '[' || ch == '{' || ch == '(') stack.push(ch);
            else if (stack.isEmpty()) {
                return false;
            } else {
                char top = stack.pop();
                if (ch == ')' && top != '(') return false;
                if (ch == ']' && top != '[') return false;
                if (ch == '}' && top != '{') return false;
            }
        }
        return stack.isEmpty();
    }

    public static int lengthOfLongestSubstring(String s) {
        HashSet<Character> window = new HashSet<>();
        int max = 0;
        for (int i = 0; i < s.length(); i++) {
            int j = Math.max(i + window.size(), 0);
            while (j < s.length() && window.add(s.charAt(j))) {
                if (window.size() > max) max = window.size();
                j++;
            }
            window.remove(s.charAt(i));
        }
        return max;
    }

    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int m = nums2.length;
        int totalLength = n + m;

        int targetIdx2 = totalLength / 2;
        int n_ind = 0, m_ind = 0;

        int current = 0;
        int previous = 0;

        for (int i = 0; i <= targetIdx2; i++) {
            previous = current;

            if (n_ind < n && (m_ind >= m || nums1[n_ind] <= nums2[m_ind])) {
                current = nums1[n_ind];
                n_ind++;
            } else {
                current = nums2[m_ind];
                m_ind++;
            }
        }

        if (totalLength % 2 != 0) {
            return current;
        }

        return (double) (previous + current) / 2.0;
    }

    public static ListNode mergeKLists(ListNode[] lists) {
        if (lists == null || lists.length == 0) return null;
        ListNode res = new ListNode();
        ListNode current = res;
        while (true) {
            int min_j = -1;
            for (int j = 0; j < lists.length; j++) {
                if (lists[j] != null) {
                    if (min_j == -1 || lists[j].val < lists[min_j].val) min_j = j;
                }
            }
            if (min_j == -1) break;

            current.next = lists[min_j];
            current = current.next;

            lists[min_j] = lists[min_j].next;
        }
        return res.next;
    }

    public boolean isPalindrome(int x) {
        String str = Integer.toString(x);
        boolean res = true;
        int len = 0;

        for (int i = 0; i <= str.length() / 2; i++) {
//            if(i == str.length()/2 && str.length() % 2 != 0)
            if (str.charAt(i) != str.charAt(str.length() - i - 1)) {
                res = false;
                return res;
            }
        }

        return res;
    }

    public List<List<Integer>> generate(int numRows) {
        if (numRows <= 0) return new ArrayList<>();
        List<List<Integer>> res = new ArrayList<List<Integer>>();
        for (int i = 0; i != numRows; i++) {
            List<Integer> row = new ArrayList<>();
            for (int j = 0; j != i + 1; j++) {
                if (j == 0 || j == i) {
                    row.add(1);
                } else {
                    List<Integer> prevRow = res.get(i - 1);

                    int val = prevRow.get(j - 1) + prevRow.get(j);
                    row.add(val);
                }
            }
            res.add(row);
        }
        return res;
    }

    public List<Integer> getRow(int rowIndex) {
        if (rowIndex < 0) return new ArrayList<>();
        List<List<Integer>> res = new ArrayList<List<Integer>>();
        for (int i = 0; i != rowIndex + 1; i++) {
            List<Integer> row = new ArrayList<>();
            for (int j = 0; j != i + 1; j++) {
                if (j == 0 || j == i) {
                    row.add(1);
                } else {
                    List<Integer> prevRow = res.get(i - 1);

                    int val = prevRow.get(j - 1) + prevRow.get(j);
                    row.add(val);
                }
            }
            res.add(row);
        }
        return res.getLast();
    }

    public static String longestCommonPrefix(String[] strs) {
        StringBuilder res = new StringBuilder();
        int len = 0;
        for (int i = 0; i < strs.length; i++) {
            if (strs[i].isEmpty()) {
                return res.toString();
            }
            if (strs[i].length() < len || len == 0) len = strs[i].length();
        }
        for (int i = 0; i < len; i++) {
            for (int j = 0; j < strs.length; j++) {
                if (j == 0) {
                    res.append(strs[j].charAt(i));
                } else {
                    if (res.charAt(i) != strs[j].charAt(i)) {
                        res.deleteCharAt(i);
                        return res.toString();
                    }
                }
            }
        }
        return res.toString();
    }

    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if (list1 == null) return list2;
        if (list2 == null) return list1;

        ListNode res = new ListNode();
        ListNode current = res;
        while (true) {
            if (list1 == null && list2 == null) break;
            else if (list1 == null) {
                current.next = list2;
                break;
            } else if (list2 == null) {
                current.next = list1;
                break;
            } else if (list1.val > list2.val) {
                current.next = list2;
                list2 = list2.next;
                current = current.next;
            } else {
                current.next = list1;
                list1 = list1.next;
                current = current.next;
            }

        }
        return res.next;
    }

    public static int pairSum(ListNode head) {
        ArrayList<Integer> arr = new ArrayList<>();
        ListNode cur = head;
        while (head != null) {
            arr.add(head.val);
            head = head.next;
        }
        int len = arr.size();

        if (len == 1) {
            return head.val;
        }
        int i = 0;
        int max = arr.get(0);
        while (i < len / 2) {
            if (arr.get(i) + arr.get(len - i - 1) > max) max = arr.get(i) + arr.get(len - i - 1);
            i++;
        }
        return max;

    }

    public ListNode deleteMiddle(ListNode head) {
        if (head == null) return head;
        if (head.next == null) return head.next;
        ListNode temp = head;
        int len = 0;
        while (temp != null) {
            temp = temp.next;
            len++;
        }
        temp = head;

        int i = 0;
        while (i < len / 2 - 1) {
            temp = temp.next;
            i++;
        }
        if (temp.next != null)
            temp.next = temp.next.next;

        return head;
    }

    public static String processStr(String s, long k) {
        StringBuilder str = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) >= 'a' && s.charAt(i) <= 'z') {
                str.append(s.charAt(i));
            } else if (s.charAt(i) == '%') {
                str.reverse();
            } else if (s.charAt(i) == '*') {
                if (!str.isEmpty()) {
                    str.deleteCharAt(str.length() - 1);
                }
            } else if (s.charAt(i) == '#') {
                str.append(str);
            }
        }
        return str.toString();
    }

    public static double angleClock(int hour, int minutes) {
        int min_Angle = minutes * 6;
        double hour_Angle = 0;
        if (hour == 12) hour_Angle = (double) min_Angle / 12;
        else hour_Angle = (double) min_Angle / 12 + (double) hour * 30;
        double res = Math.abs(hour_Angle - min_Angle);
        if (res > 180) res = 360 - res;
        return res;
    }

    public char nextGreatestLetter(char[] letters, char target) {
        for (int i = 0; i < letters.length; i++) {
            if (letters[i] > target) return letters[i];
        }
        return letters[0];
    }

    public int largestAltitude(int[] gain) {
        int res = 0;
        int max = 0;
        for (int i = 0; i < gain.length; i++) {
            res += gain[i];
            if (res > max) max = res;
        }
        return max;
    }

    public int majorityElementES(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int len = nums.length;
        for (int i = 0; i < len; i++) {
            if (map.containsKey(nums[i]) && map.get(nums[i]) >= len / 2) return nums[i];
            if (map.containsKey(nums[i])) map.replace(nums[i], map.get(nums[i]) + 1);
            else map.put(nums[i], 1);
        }
        return 0;
    }

//    public boolean isPalindrome(String s) {
//        boolean res = true;
//        int left = 0;
//        int right = s.length() - 1;
//        char cLeft;
//        char cRight;
//
//        while (res && left < right) {
//
//            if (!Character.isAlphabetic(s.charAt(left)) && !Character.isDigit(s.charAt(left))) {
//                left++;
//                continue;
//            } else if (!Character.isDigit(s.charAt(left))) {
//                cLeft = Character.toLowerCase(s.charAt(left));
//            } else cLeft = s.charAt(left);
//            if (!Character.isAlphabetic(s.charAt(right)) && !Character.isDigit(s.charAt(right))) {
//                right--;
//                continue;
//            } else if (!Character.isDigit(s.charAt(right))) {
//                cRight = Character.toLowerCase(s.charAt(right));
//            } else cRight = s.charAt(right);
//            if (left == right || left > right) break;
//            if (cRight != cLeft) {
//                res = false;
//                break;
//            }
//            left++;
//            right--;
//
//        }
//        return res;
//    }

    public static String sortString(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }

        char[] chars = input.toCharArray();

        Arrays.sort(chars);

        return new String(chars);
    }

    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        for (int i = 0; i < strs.length; i++) {
            String temp = sortString(strs[i]);
            if (map.containsKey(temp)) {
                List<String> list = map.get(temp);
                list.add(strs[i]);
            } else {
                List<String> list = new ArrayList<>();
                list.add(strs[i]);
                map.put(temp, list);
            }
        }
        List<List<String>> res = new ArrayList<>(map.values());
        return res;
    }

    public int maxProfit(int[] prices) {
        int max_Profit = 0;
        int min = prices[0];
        int max_Profit2 = 0;
        int min2 = prices[0];
        boolean take1 = false;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] < min2) {
                if (prices[i] < min)
                    min = prices[i];
                else
                    min2 = prices[i];
                continue;
            }
            if (prices[i] - min2 > max_Profit2) {
                if (prices[i] - min > max_Profit) {
                    max_Profit = prices[i] - min;
                    min = prices[i];
                    take1 = true;
                } else if (take1) {
                    max_Profit2 = prices[i] - min2;
                    min2 = prices[i];
                }
            }
        }
        return max_Profit + max_Profit2;
    }

    public static int maxIceCream(int[] costs, int coins) {
        if (costs == null || costs.length == 0) return 0;
        Arrays.sort(costs);
        int res = 0;
        for (int i = 0; i < costs.length; i++) {
            if (costs[i] < coins) {
                coins -= costs[i];
                res++;
            } else break;
        }

        return res;

    }

    public static int removeElement(int[] nums, int val) {
        if (nums == null || nums.length == 0) return 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == val) {
                int j = 1;
                while (nums.length - j > i) {
                    if (nums[nums.length - j] == val) {
                        j++;
                    } else {
                        int temp = nums[i];
                        nums[i] = nums[nums.length - j];
                        nums[nums.length - j] = val;
                        break;
                    }
                }
            }
        }
        int k = 0;
        while (k < nums.length && nums[k] != val) {
            k++;
        }
        return k;
    }

    public static int strStr(String haystack, String needle) {
        if (haystack.length() < needle.length()) return -1;
        if (haystack.equals(needle)) return 0;
        int res = -1;
        for (int i = 0; i < haystack.length(); i++) {
            for (int j = 0; j < needle.length(); j++) {
                if ((i + j < haystack.length()) && haystack.charAt(i + j) == needle.charAt(j)) {
                    if (j == 0) {
                        res = i;
                    }
                    if (j == needle.length() - 1) return res;
                } else {
                    res = -1;
                    break;
                }
            }

        }
        return res;
    }

    public static int maxNumberOfBalloons(String text) {
        HashMap<Character, Integer> res = new HashMap<>();
        for (char c : text.toCharArray()) {
            if (c == 'b' || c == 'a' || c == 'l' || c == 'o' || c == 'n') {
                res.put(c, res.getOrDefault(c, 0) + 1);
            }
        }
        int min = -1;
        res.put('l', res.getOrDefault('l', 0) / 2);
        res.put('o', res.getOrDefault('o', 0) / 2);
        String str = "balon";
        for (char key : str.toCharArray()) {
            if (min > res.getOrDefault(key, 0) || min == -1) min = res.getOrDefault(key, 0);
        }
        return min;
    }

    public int[] plusOne(int[] digits) {
        if (digits == null || digits.length == 0) return null;
        boolean flag = false;
        for (int i = digits.length - 1; i >= 0; i--) {
            if (digits[i] != 9) {
                digits[i] += 1;
                break;
            } else {
                digits[i] = 0;
                if (i == 0) flag = true;
            }
        }
        if (flag) {
            int[] res = new int[digits.length + 1];
            digits[0] = 1;
            for (int i = digits.length - 1; i >= 0; i--) {
                res[i] = digits[i];
            }
            return res;
        }
        return digits;
    }

    public static String addBinary(String a, String b) {
        StringBuilder res = new StringBuilder();
        int i = a.length() - 1;
        int j = b.length() - 1;
        int dop = 0;
        while (i >= 0 || j >= 0) {
            if (i >= 0 && j >= 0) {
                char ac = a.charAt(i);
                char bc = b.charAt(j);
                if (ac == bc & ac == '1') {
                    res.append(dop);
                    dop = 1;
                } else if (ac == bc) {
                    res.append(dop);
                    dop = 0;
                } else {
                    res.append((dop + 1) % 2);
                }
                i--;
                j--;
            } else if (j >= 0) {
                char bc = b.charAt(j);
                if (bc == '1') {
                    res.append((dop + 1) % 2);
                } else {
                    res.append(dop);
                    dop = 0;
                }
                j--;
            } else {
                char ac = a.charAt(i);
                if (ac == '1') {
                    res.append((dop + 1) % 2);
                } else {
                    res.append(dop);
                    dop = 0;
                }
                i--;
            }
            if (i < 0 && j < 0 && dop == 1) {
                res.append(dop);
                break;
            }
        }
        return res.reverse().toString();
    }

    public static int mySqrt(int x) {
        int i = 0;
        while (true) {
            if (i * i > x && i * i > 0) {
                return i - 1;
            }
            i++;
        }
    }

    public static boolean isValidSudoku(char[][] board) {
        Set<Character>[] rows = new HashSet[9];
        Set<Character>[] cols = new HashSet[9];
        Set<Character>[] boxes = new HashSet[9];
        for (int i = 0; i < 9; i++) {
            rows[i] = new HashSet<>();
            cols[i] = new HashSet<>();
            boxes[i] = new HashSet<>();
        }

        for (int i = 0; i != 9; i++) {
            for (int j = 0; j != 9; j++) {
                char value = board[i][j];
                if (value == '.') continue;

                int box_id = (i / 3) * 3 + j / 3;

                if (rows[i].contains(value) || cols[j].contains(value) || boxes[box_id].contains(value)) {
                    return false;
                }
                rows[i].add(value);
                cols[j].add(value);
                boxes[box_id].add(value);
            }
        }
        return true;
    }

    public static boolean isValidCell(char[][] board, int i, int j, char val) {
        int box_id = i / 3 * 3 + j / 3;
        for (int k = 0; k != 9; k++) {
            if (board[i][k] == val) return false;
            if (board[k][j] == val) return false;

            int r = (i / 3) * 3 + k / 3;
            int c = (j / 3) * 3 + k % 3;
            if (board[r][c] == val) return false;
        }
        return true;
    }

    public static boolean solve(char[][] board) {
        String str = "123456789";
        for (int i = 0; i != 9; i++) {
            for (int j = 0; j != 9; j++) {
                char val = board[i][j];
                if (val != '.') continue;
                for (char c : str.toCharArray()) {
                    if (isValidCell(board, i, j, c)) {
                        board[i][j] = c;
                        if (solve(board)) return true;
                    }

                    board[i][j] = '.';
                }
                return false;
            }
        }
        return true;
    }

    public void solveSudoku(char[][] board) {
        solve(board);
    }

    public static int myAtoi(String s) {
        List<Character> res_list = new ArrayList<>();
        boolean negative = false;
        boolean iswhitespace = true;
        for (int i = 0; i != s.length(); i++) {
            char c = s.charAt(i);
            if (iswhitespace && c == ' ') continue;

            if (iswhitespace && c == '-') {
                negative = true;
                iswhitespace = false;
                continue;
            } else if (iswhitespace && c == '+') {
                iswhitespace = false;
                continue;
            }
            if (c >= '0' && c <= '9') {
                iswhitespace = false;
                res_list.add(c);
            } else {
                break;
            }
        }
        long res = 0;
        for (int i = 0; i < res_list.size(); i++) {
            res += (long) ((res_list.get(i) - 48) * Math.pow(10, res_list.size() - i - 1));
            if (res > (long) Integer.MAX_VALUE + 1 || res < (long) Integer.MIN_VALUE - 1) break;
        }
        if (negative) {
            res = res * -1;
            if (res < Integer.MIN_VALUE) return Integer.MIN_VALUE;
        } else if (res > Integer.MAX_VALUE) return Integer.MAX_VALUE;
        return (int) res;
    }

    public int lengthOfLastWord(String s) {
        int length = 0;
        boolean word = false;
        for (int i = s.length() - 1; i >= 0; i--) {
            if (s.charAt(i) == ' ' && !word) {
                continue;
            } else if (s.charAt(i) != ' ') {
                length++;
                word = true;
            } else {
                break;

            }
        }

        return length;
    }

    public static int sumAndMultiply1(int n) {
        int sum = 0;
        int res = 0;
        int i = 1;
        while (true) {
            int x = n % 10;
            if (x != 0) {
                res += x * i;
                sum += x;
                i *= 10;
            }
            if (n < 10) break;
            n /= 10;
        }
        return res * sum;
    }

    public static int[] sumAndMultiply(String s, int[][] queries) {
        if (queries == null || queries.length == 0) return null;
        int[] res = new int[queries.length];
        int i = 0;
        for (int[] q : queries) {
            int sub_digit = myAtoi(s.substring(q[0], q[1] + 1));
            res[i] = sumAndMultiply1(sub_digit);
            i++;
        }
        return res;
    }

    public boolean isSameTree(TreeNode p, TreeNode q) {
        if (q == null && p == null) return true;
        if (q == null || p == null || q.val != p.val) {
            return false;
        }
        if (p.left != null) {
            if (q.left == null) return false;
            if (!isSameTree(p.left, q.left)) return false;
        } else if (q.left != null) {
            return false;
        }
        if (p.right != null) {
            if (q.right == null) return false;
            if (!isSameTree(p.right, q.right)) return false;
        } else if (q.right != null) {
            return false;
        }
        return true;
    }

    public static boolean isSymmetricLeftAndRight(TreeNode q, TreeNode p) {
        if (q == null && p == null) return true;
        if (q == null || p == null || q.val != p.val) {
            return false;
        }
        if (p.left != null) {
            if (q.right == null) return false;
            if (!isSymmetricLeftAndRight(p.left, q.right)) return false;
        } else if (q.right != null) {
            return false;
        }
        if (p.right != null) {
            if (q.left == null) return false;
            if (!isSymmetricLeftAndRight(p.right, q.left)) return false;
        } else if (q.left != null) {
            return false;
        }
        return true;
    }

    public static boolean isSymmetric(TreeNode root) {
        if (root == null) return true;
        if (root.left == null && root.right == null) return true;
        if (root.left == null || root.right == null) return false;
        if (root.left.val != root.right.val) return false;
        return (isSymmetricLeftAndRight(root.left, root.right));
    }

    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        if (root == null) return new ArrayList<>();
        res.addAll(inorderTraversal(root.left));
        res.add(root.val);
        res.addAll(inorderTraversal(root.right));
        return res;
    }

    public static boolean isInterleave(String s1, String s2, String s3) {
        if (s1.length() + s2.length() != s3.length()) return false;
        int poiner1 = 0;
        int poiner2 = 0;
        boolean flag_poiner1 = true;
        boolean flag_poiner2 = true;

        while (poiner1 < s1.length() || poiner2 < s2.length()) {
            if (flag_poiner1) {
                if (poiner1 < s1.length() && s1.charAt(poiner1) == s3.charAt(poiner1 + poiner2)) {
                    poiner1++;
                } else if (poiner2 < s2.length() && s2.charAt(poiner2) == s3.charAt(poiner2 + poiner1)) {
                    poiner2++;
                    flag_poiner1 = false;
                    flag_poiner2 = true;
                } else {
                    return false;
                }
            } else if (flag_poiner2) {
                if (poiner2 < s2.length() && s2.charAt(poiner2) == s3.charAt(poiner1 + poiner2)) {
                    poiner2++;
                } else if (poiner1 < s1.length() && s1.charAt(poiner1) == s3.charAt(poiner2 + poiner1)) {
                    poiner1++;
                    flag_poiner2 = false;
                    flag_poiner1 = true;
                } else {
                    return false;
                }
            }
        }

        return true;
    }

    public static int numOfStrings(String[] patterns, String word) {
        int count = 0;

        for (String str : patterns) {
            if (word.contains(str)) {
                count++;
            }
        }
        return count;
    }

    public static TreeNode sortedArrayToBST(int[] nums) {
        if (nums == null || nums.length == 0) return null;
        TreeNode res = new TreeNode();
        int len = nums.length;
        res.val = nums[len / 2];
        int[] Left = new int[len / 2];
        int[] Right = new int[len - len / 2 - 1];
        for (int i = 0; i < len; i++) {
            if (i < len / 2) {
                Left[i] = nums[i];
            } else if (i > len / 2) {
                Right[i - len / 2 - 1] = nums[i];
            }
        }
        TreeNode temp = sortedArrayToBST(Left);
        if (temp != null) {
            res.left = temp;
        }
        temp = sortedArrayToBST(Right);
        if (temp != null) {
            res.right = temp;
        }
        return res;
    }

    public TreeNode sortedListToBST(ListNode head) {
        List<Integer> Arr = new ArrayList<>();
        while (head != null) {
            Arr.add(head.val);
            head = head.next;
        }
        int[] nums = Arr.stream().mapToInt(Integer::intValue).toArray();
        TreeNode res = sortedArrayToBST(nums);
        return res;
    }

    public static List<Integer> sequentialDigits(int low, int high) {
        if (low > high) return new ArrayList<>();
        List<Integer> res = new ArrayList<>();
        int temp = 1;
        for (int i = 2; i < 10; i++) {
            for (int j = temp; j < 9; j++) {
                temp = temp * 10 + j + 1;
                if (temp >= low && temp <= high)
                    res.add(temp);
            }
            temp = i;
        }

        Collections.sort(res);
        return res;
    }

    public static int[] arrayRankTransform(int[] arr) {
        int[] sortedArr = arr.clone();
        Arrays.sort(sortedArr);
        HashMap<Integer, Integer> map = new HashMap<>();
        int rank = 1;
        int len = arr.length;
        for (int i = 0; i < len; i++) {
            int num = sortedArr[i];
            if (!map.containsKey(num)) {
                map.put(num, rank);
                rank++;
            }
        }
        for (int i = 0; i < len; i++) {
            arr[i] = map.get(arr[i]);
        }
        return arr;
    }

    public void rotate(int[][] matrix) {
        int len = matrix.length;
        for (int i = 0; i < len; i++) {
            for (int j = i; j < len; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }

        for (int i = 0; i < len / 2; i++) {
            for (int j = 0; j < len; j++) {
                int temp = matrix[j][i];
                matrix[j][i] = matrix[j][len - i - 1];
                matrix[j][len - i - 1] = temp;
            }
        }

    }

    public static List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> res = new ArrayList<>();
        if (matrix == null || matrix[0] == null) return res;
        int top = 0, bottom = matrix.length - 1;
        int left = 0, right = matrix[0].length - 1;

        while (top <= bottom && left <= right) {
            for (int i = left; i <= right; i++) {
                res.add(matrix[top][i]);
            }
            top++;
            for (int i = top; i <= bottom; i++) {
                res.add(matrix[i][right]);
            }
            right--;
            if (top <= bottom) {
                for (int j = right; j >= left; j--)
                    res.add(matrix[bottom][j]);
                bottom--;
            }

            if (left <= right) {
                for (int i = bottom; i >= top; i--)
                    res.add(matrix[i][left]);
                left++;
            }
        }
        return res;
    }

    public static int[][] generateMatrix(int n) {
        int[][] res = new int[n][n];
        int top = 0, bottom = n - 1;
        int left = 0, right = n - 1;
        int count = 1;
        while (top <= bottom && left <= right) {
            for (int i = left; i <= right; i++) {
                res[top][i] = count;
                count++;
            }
            top++;
            for (int i = top; i <= bottom; i++) {
                res[i][right] = count;
                count++;
            }
            right--;
            if (top <= bottom) {
                for (int j = right; j >= left; j--) {
                    res[bottom][j] = count;
                    count++;
                }
                bottom--;
            }

            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    res[i][left] = count;
                    count++;
                }
                left++;
            }
        }
        return res;
    }

    public static char findTheDifference(String s, String t) {
        char s2 = 0;
        char t2 = 0;
        int len = s.length();
        for (int i = 0; i != len; i++) {
            s2 += s.charAt(i);
            t2 += t.charAt(i);
        }
        t2 += t.charAt(len);
        return (char) (t2 - s2);

    }

    public List<Integer> majorityElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int len = nums.length;
        List<Integer> res = new ArrayList<>();
        if (len == 1) {
            res.add(nums[0]);
            return res;
        }
        for (int num : nums) {
            if (map.containsKey(num)) map.replace(num, map.get(num) + 1);
            else map.put(num, 1);
        }
        for (int num : map.keySet()) {
            if (map.get(num) > len / 3) res.add(num);
        }
        return res;
    }

    public static int GCD_Evklid_rec(int a, int b) {
        if (b == 0) return a;
        else return GCD_Evklid_rec(b, a % b);
    }

    public static int GCD_Evklid(int a, int b) {
        while (b != 0) {
            int temp = a;
            a = b;
            b = temp % b;
        }
        return a;
    }

    public static int gcdOfOddEvenSums(int n) {
        return GCD_Evklid(n * n, n * n + n);
    }

    public int findGCD(int[] nums) {
        int min = nums[0];
        int max = nums[0];
        for (int num : nums) {
            if (num > max) max = num;
            else if (num < min) min = num;
        }
        return GCD_Evklid(min, max);
    }

    public boolean uniformArray(int[] nums1) {
//        int minEven = -1;
//        HashSet<Integer> oddSet = new HashSet<>();
//        HashSet<Integer> evenSet = new HashSet<>();
//
//        for(int i = 0; i < nums1.length; i++){
//            int nI = nums1[i];
//            if(minEven == -1 || minEven > nI){
//                if(nI % 2 == 1)
//                    minEven = nI;
//            }
//        }
//
//        for(int i = 0; i < nums1.length; i++){
//            int ni = nums1[i];
//            if(ni % 2 == 0){
//                oddSet.add(i);
//                if(ni - minEven >= 1){
//                    evenSet.add(i);
//                }
//            }
//            else {
//                evenSet.add(i);
//                if(ni - minEven >= 1){
//                    oddSet.add(i);
//                }
//            }
//        }
//        return (oddSet.size() == nums1.length || evenSet.size() == nums1.length);

        boolean odd = true;
        int min = Integer.MAX_VALUE;

        for (int i = 0; i < nums1.length; i++) {
            int ni = nums1[i];
            if (ni < min) min = ni;

            if (ni % 2 == 1) odd = false;
        }

        return odd || min % 2 == 1;
    }

    public static int firstStableIndex(int[] nums, int k) {
        int len = nums.length;
        int maxRight = Integer.MIN_VALUE;
        int[] minLeft = new int[len];
        minLeft[len - 1] = nums[len - 1];

        for (int i = len - 1; i > 0; i--) {
            if (nums[i - 1] < minLeft[i]) minLeft[i - 1] = nums[i - 1];
            else minLeft[i - 1] = minLeft[i];
        }

        for (int i = 0; i < len; i++) {
            if (maxRight < nums[i]) {
                maxRight = nums[i];
            }
            if (maxRight - minLeft[i] <= k) return i;
        }

        return -1;
    }

    public boolean hasCycle(ListNode head) {
        HashSet<ListNode> set = new HashSet<>();
        if (head == null) return false;
        while (head.next != null) {
            if (set.add(head)) {
                head = head.next;
            } else return true;
        }
        return false;
    }

    public ListNode detectCycle(ListNode head) {
        HashSet<ListNode> set = new HashSet<>();
        if (head == null) return null;
        while (head.next != null) {
            if (set.add(head)) {
                head = head.next;
            } else return head;
        }
        return null;
    }

    public String removeDuplicates(String s) {
        if (s.isEmpty()) return "";
        ArrayDeque<Character> stack = new ArrayDeque<>();
        for (int i = s.length() - 1; i >= 0; i--) {
            stack.push(s.charAt(i));
        }
        StringBuilder res = new StringBuilder();
        res.append(stack.pop());
        char c;
        for (int i = 1; i < s.length(); i++) {
            c = stack.pop();
            if (!res.isEmpty() && res.charAt(res.length() - 1) == c) {
                res.deleteCharAt(res.length() - 1);
                continue;
            } else {
                res.append(c);
            }

        }
        return res.toString();
    }

    public int findDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for (int num : nums) {
            if (set.add(num)) continue;
            else return num;
        }
        return -1;
    }

    public int distributeCandies(int[] candyType) {
        HashSet<Integer> candieSet = new HashSet<>();
        int len = candyType.length;
        for (int i = 0; i < len; i++) {
            if (candieSet.size() >= len / 2) break;

            if (candieSet.add(candyType[i])) continue;

        }

        return candieSet.size();
    }

    public static int binarySearch(int[] nums, int k, int i, int j) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == k && mid != j && mid != i) return mid;
            else if (nums[mid] > k) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return -1;
    }

    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        int len = nums.length;

        Set<String> seen = new HashSet<>();

        for (int i = 0; i < len; i++) {
            for (int j = i + 1; j < len; j++) {
                if (nums[i] == nums[j] && nums[i] == 0) {
                    String key = "0,0,0";

                    if (!seen.contains(key) && binarySearch(nums, 0, i, j) != -1) {
                        seen.add(key);
                        res.add(Arrays.asList(0, 0, 0));
                    }
                    continue;
                }
                int k = -(nums[i] + nums[j]);

                int[] tripletArr = {nums[i], nums[j], k};
                Arrays.sort(tripletArr);
                String key = tripletArr[0] + "," + tripletArr[1] + "," + tripletArr[2];

                if (!seen.contains(key) && binarySearch(nums, k, i, j) != -1) {
                    seen.add(key);
                    res.add(Arrays.asList(tripletArr[0], tripletArr[1], tripletArr[2]));
                }
            }
        }
        return res;
    }

    public static int[] averageOfTree(TreeNode node) {
        if (node == null)
            return new int[]{0, 0, 0};

        int[] left = averageOfTree(node.left);
        int[] right = averageOfTree(node.right);
        int[] res = new int[3];

        res[0] = left[0] + right[0] + node.val;
        res[1] = left[1] + right[1] + 1;
        res[2] = left[2] + right[2] + ((res[0] / res[1] == node.val) ? 1 : 0);

        return res;
    }

    public int averageOfSubtree(TreeNode root) {
        return averageOfTree(root)[2];
    }

    public boolean isRectangleOverlap(int[] rec1, int[] rec2) {
        return !(rec1[2] <= rec2[0] || rec2[2] <= rec1[0] || rec1[3] <= rec2[1] || rec2[3] <= rec1[1]);
    }

    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
        TreeSet<Long> window = new TreeSet<>();// бинарное дерево с уникальными значениями

        for (int i = 0; i < nums.length; i++) {
            if (i > indexDiff) {
                window.remove((long) nums[i - indexDiff - 1]);
            }

            long x = nums[i];
            Long candidate = window.ceiling(x - (long) valueDiff); // ceiling ищет число >= x - valueDiff

            if (candidate != null && candidate <= valueDiff + x) {
                return true;
            }

            window.add(x);
        }
        return false;
    }

    public int missingNumber(int[] nums) {
        /* // 1
        Arrays.sort(nums);
        for(int i = 0; i < nums.length; i++){
            if(nums[i] != i) return i;
        }
        return nums[nums.length - 1] + 1;

        // 2
        HashSet<Integer> set = new HashSet<>();
        int len = nums.length;

        for(int i = 0; i < len; i++)
            set.add(nums[i]);

        for(int i = 0; i < len; i++)
            if(!set.contains(i)) return i;

        return len;
        */
        // 3
        int arrSum = 0;
        int len = nums.length;
        int seqSum = (len * (len + 1)) / 2;
        for (int i = 0; i < len; i++) {
            arrSum += nums[i];
        }
        return seqSum - arrSum;
    }

    public TreeNode invertTree(TreeNode root) {
        if (root == null) return null;
        if (root.left != null) {
            invertTree(root.left);
        }
        if (root.right != null) {
            invertTree(root.right);
        }
        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;

        return root;
    }

    public static List<String> summaryRanges(int[] nums) {
        if (nums == null || nums.length == 0) return new ArrayList<>();
        List<String> res = new ArrayList<>();
        int start = nums[0];
        int finish = nums[0];
        for (int i = 1; i != nums.length; i++) {
            if (finish == nums[i] - 1) {
                finish++;
                continue;
            } else if (start == finish) {
                res.add(String.valueOf(start));
                start = nums[i];
                finish = start;
            } else {
                res.add(start + "->" + finish);
                start = nums[i];
                finish = start;
            }
        }
        boolean b = start == finish ? res.add(String.valueOf(start)) : res.add(start + "->" + finish);
        ;
        return res;
    }

    public static int climbStairs(int n, int[] costs) {
        int[] minCost = new int[n + 1];
        minCost[0] = 0;
        for (int i = 0; i != n; i++) {
            if (i == 0) {
                minCost[i + 1] = costs[i] + 1;
            } else if (i == 1) {
                minCost[i + 1] = Math.min(minCost[i] + costs[i] + 1,
                        minCost[i - 1] + costs[i] + 4);
            } else {
                minCost[i + 1] = Math.min(minCost[i - 2] + costs[i] + 9,
                        (Math.min(minCost[i] + costs[i] + 1,
                                minCost[i - 1] + costs[i] + 4)));
            }
        }
        return minCost[n];
    }

    public static int climbStairsOptimal(int n, int[] costs) {
        int[] minCost = new int[]{0, 0, 0};

        for (int i = 0; i < n; i++) {
            if (i == 0) {
                minCost[0] = costs[i] + 1;
            } else if (i == 1) {
                minCost[1] = Math.min(minCost[0] + costs[i] + 1,
                        costs[i] + 4);
            } else if (i == 2) {
                minCost[2] = Math.min(minCost[1] + costs[i] + 1,
                        Math.min(minCost[0] + costs[i] + 4,
                                costs[i] + 9));
            } else {
                int temp = minCost[2];
                minCost[2] = Math.min(minCost[2] + costs[i] + 1,
                        Math.min(minCost[1] + costs[i] + 4,
                                minCost[0] + costs[i] + 9));
                minCost[0] = minCost[1];
                minCost[1] = temp;
            }
        }

        if (n == 1) return minCost[0];
        if (n == 2) return minCost[1];
        return minCost[2];
    }

    public static int singleNumber(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i])) {
                map.replace(nums[i], map.get(nums[i]) + 1);
            } else {
                map.put(nums[i], 1);
            }
        }
        for (int i : map.keySet()) {
            if (map.get(i) == 1) return i;
        }
        return 0;
    }

//    public int[] twoSum(int[] nums, int target) {
//        HashMap<Integer, Integer> set = new HashMap<>();
//        int[] res = new int[2];
//        for (int i = 0; i < nums.length; i++) {
//
//            if (set.containsKey(target - nums[i]) && set.get(target - nums[i]) != i) {
//                res[0] = set.get(target - nums[i]);
//                res[1] = i;
//            } else set.put(nums[i], i);
//        }
//        return res;
//    }

    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> frequency = new HashMap<>();

        for (int num : nums) {
            frequency.put(num, frequency.getOrDefault(num, 0) + 1);
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>(
                (a, b) -> Integer.compare(frequency.get(a), frequency.get(b))
        );

        for (int res : frequency.keySet()) {
            pq.offer(res);

            if (pq.size() > k) {
                pq.poll();
            }
        }

        int[] res = new int[k];

        for (int i = 0; i < k; i++) {
            res[i] = pq.poll();
        }

        return res;
    }

    public static int myBinarySearch(int[] arr, int target, int left, int right) {
        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                return mid;
            }
            if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    public static int mySearch(int[] nums, int target, int leftInd, int rightInd) {
        int len = nums.length;
        if (leftInd < rightInd) {
            int mid = leftInd + (rightInd - leftInd) / 2;
            if (mid == leftInd) {
                if (target == nums[leftInd]) return leftInd;
                else if (target == nums[rightInd]) return rightInd;
            }
            if (nums[leftInd] < nums[mid]) {
                //слева отсортировано
                if (target >= nums[leftInd] && target <= nums[mid]) {
                    return myBinarySearch(nums, target, leftInd, mid);
                } else {
                    return mySearch(nums, target, mid, rightInd);
                }
            } else {
                //Справа отсортировано

                if (target >= nums[mid] && target <= nums[rightInd]) {
                    return myBinarySearch(nums, target, mid, rightInd);
                } else {
                    return mySearch(nums, target, leftInd, mid);
                }
            }
        } else if (leftInd == rightInd && nums[leftInd] == target) {
            return leftInd;
        }
        return -1;
    }

    public static int search(int[] nums, int target) {
        int len = nums.length;
        int leftInd = 0;
        int rightInd = len - 1;

        return mySearch(nums, target, leftInd, rightInd);
    }

    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) return result;

        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int qSize = queue.size();
            List<Integer> level = new ArrayList<>();

            for (int i = 0; i < qSize; i++) {
                TreeNode node = queue.poll();
                TreeNode left = node.left;
                TreeNode right = node.right;

                level.add(node.val);

                if (left != null) queue.offer(left);
                if (right != null) queue.offer(right);
            }
            result.add(level);
        }
        return result;
    }

    public int rob(int[] nums) {
        int[] dp = new int[nums.length];
        dp[0] = nums[0];

        for (int i = 1; i < nums.length; i++) {
            if (i == 1) {
                dp[1] = Math.max(dp[0], nums[1]);
            } else {
                dp[i] = Math.max(dp[i - 1], dp[i - 2] + nums[i]);
            }
        }
        return dp[dp.length - 1];
    }

    public int[] productExceptSelf(int[] nums) { // 1 2 3 4
        int len = nums.length;
        int pref = 1;
        int post = 1;
        int[] res = new int[len];
        res[len - 1] = 1; // 0 0 0 1

        for (int i = len - 2; i >= 0; i--) {
            post *= nums[i + 1]; // 1 * 4
            res[i] = post; // 24 12 4 1
        }

        for (int i = 1; i < len; i++) {
            pref *= nums[i - 1];
            res[i] *= pref; // 24 12 8 6
        }
        return res;
    }

    public List<Number> copyNumbers(List<? extends Number> list) {
        List<Number> res = new ArrayList<>();
        for (Number number : list) {
            res.add(number);
        }

        return res;
    }

    public ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode next;

        while (head != null) {
            next = head.next;
            head.next = prev;
            prev = head;
            head = next;
        }
        return prev;
    }

    public static void addDefaults(List<? super Integer> list){
        list.add(10);
        list.add(20);
    }

    public int maxSubArray(int[] nums) {
        int sum = 0;
        int max = nums[0];
        for(int num : nums){
            sum += num;
            if(sum > max) max = sum;
            if(sum <= 0) sum = 0;
        }

        return max;
    }

    public int climbStairs(int n) {
        if(n == 1) return 1;
        if(n == 2) return 2;
        //return climbStairs(n -1) + climbStairs(n - 2);
        int[] dp = new int[n];
        dp[0] = 1;
        dp[1] = 2;
        for(int i = 2; i < n; i++){
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        return dp[n-1];
    }

    public static boolean isPalindrome(String str){
        if(str == null) return false;
        for(int i = 0; i < str.length() / 2; i++){
            if(str.charAt(i) != str.charAt( str.length() - i - 1)){
                return false;
            }
        }
        return true;
    }

    @Test
    void isPalindromeEmpty(){
        assertTrue(isPalindrome(""));
    }
    @Test
    void isPalindromeTrue(){
        assertTrue(isPalindrome("121"));
    }
    @Test
    void isPalindromeFalse(){
        assertFalse(isPalindrome("123"));
    }

    public int hammingWeight(int n) {
        int cnt = 0;
        while (n != 0) {
            n = n & (n - 1);
            cnt++;
        }
        return cnt;
    }

    public int[] countBits(int n) {
        int[] res = new int[n +1];
        for(int i = 0; i <= n; i++){
            res[i] = hammingWeight(i);
        }
        return res;
    }

    public static Optional<User> repositoryNotNull(String email){
        User res = new User(1L, email);
        return Optional.of(res);
    }
    public static Optional<User> repositoryNull(String str){
        User res = null;
        return Optional.ofNullable(res);
    }


    public int[] twoSum(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while(left <= right){
            if(nums[left] + nums[right] > target){
                right--;
            }
            else if(nums[left] + nums[right] < target){
                left++;
            } else return new int[] {left + 1, right + 1} ;
        }
        return new int[2];
    }

    public static int maxDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int leftDepth = maxDepth(root.left);
        int rightDepth = maxDepth(root.right);

        return Math.max(leftDepth, rightDepth) + 1;
    }

    public static int checkHeight(TreeNode root){
        if(root == null) return 0;

        int leftHeight = checkHeight(root.left);
        int rightHeight = checkHeight(root.right);

        if(Math.abs(leftHeight - rightHeight) > 1 || rightHeight == -1 || leftHeight == -1) return -1;
        return Math.max(leftHeight, rightHeight) + 1;

    }
    public boolean isBalanced(TreeNode root) {
        return checkHeight(root) != -1;
    }

    public static int max = 0;

    public int diameterOfBinaryTree(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int leftDepth = diameterOfBinaryTree(root.left);
        int rightDepth = diameterOfBinaryTree(root.right);

        int diametr = leftDepth + rightDepth;
        if(diametr > max) max =diametr;
        return Math.max(leftDepth, rightDepth) + 1;
    }

    public static Map<String, Long> fromStringToMap(List<String> list){
        Map<String, Long> map = list.stream().collect(Collectors.groupingBy(s -> s, Collectors.counting()));
        return map;
    }

    public static boolean isEqualsTree(TreeNode root, TreeNode subRoot) {
        if (root == null && subRoot == null) return true;

        if (root == null ^ subRoot == null || root.val != subRoot.val) return false;

        return isEqualsTree(root.left, subRoot.left) && isEqualsTree(root.right, subRoot.right);
    }

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if (root == null) return false;
        boolean res = false;
        while (!res){

        }
        if(root.val == subRoot.val) {
            res = isEqualsTree(root, subRoot);
        }
        if(res) return true;

        res = isSubtree(root.left, subRoot);
        if(res) return true;
        res = isSubtree(root.right, subRoot);

        return res;
    }
    public static int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for(int stone : stones){
            minHeap.add(stone);
        }

        while (!minHeap.isEmpty()){
            int stone1 = minHeap.poll();
            if(minHeap.isEmpty()) return stone1;
            int stone2 = minHeap.poll();

            if(stone1 == stone2) continue;
            else minHeap.add(Math.abs(stone1 - stone2));
        }
        return 0;
    }
    public static void main(String[] args) {
        lastStoneWeight(new int[] {2,7,4,1,8,1});
    }
}
