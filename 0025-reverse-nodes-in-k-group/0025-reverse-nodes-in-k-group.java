
class Solution {
    private void reverse(int[] arr, int i, int j) {
        while (i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }

    public ListNode reverseKGroup(ListNode head, int k) {
        if (head == null || k == 1) return head;

        ListNode curr = head;
        int n = 0;

        while (curr != null) {
            curr = curr.next;
            n++;
        }

        curr = head;
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = curr.val;
            curr = curr.next;
        }

        int iter = n / k;
        int i = 0;

        while (iter-- > 0) {
            reverse(arr, i, i + k - 1);
            i += k;
        }

        ListNode dummy = new ListNode(0);
        curr = dummy;

        for (int j = 0; j < n; j++) {
            curr.next = new ListNode(arr[j]);
            curr = curr.next;
        }

        return dummy.next;
    }
}
