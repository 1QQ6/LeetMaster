package leetcode_listnode;

/**
 * 单链表节点定义（公共版）
 */
public class ListNode {
    public int val;       // 节点值
    public ListNode next; // 指向下一个节点

    /* 无参构造器 */
    public ListNode() {}

    /* 带值构造器 */
    public ListNode(int val) {
        this.val = val;
    }

    /* 同时给值和next的构造器 */
    public ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }

    /* 调试用：把链表按 1->2->3 的形式打印出来 */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        ListNode cur = this;
        while (cur != null) {
            sb.append(cur.val);
            if (cur.next != null) sb.append("->");
            cur = cur.next;
        }
        return sb.toString();
    }
}
