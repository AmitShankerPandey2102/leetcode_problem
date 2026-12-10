
class Solution {
    public int getDecimalValue(ListNode head) {

        ListNode temp = head;

        ArrayList<Integer> arr = new ArrayList<>();

        // Step 1: Store linked list values
        while (temp != null) {
            arr.add(temp.val);
            temp = temp.next;
        }

        // Step 2: Convert binary to decimal
        int sum = 0;
        int power = 0;

        for (int i = arr.size() - 1; i >= 0; i--) {

            if (arr.get(i) == 1) {
                sum += Math.pow(2, power);
            }

            power++;
        }

        return sum;
    }
}
