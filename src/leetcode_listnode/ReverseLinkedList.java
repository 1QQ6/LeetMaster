package leetcode_listnode; // 定义包名

// 定义一个类，用于反转单链表
public class ReverseLinkedList {
    // 主函数，用于测试
    public static void main(String[] args) {
        // 可在此创建链表并调用 reverseList 进行测试
    }
    // 反转链表函数，传入链表头节点，返回新头节点
    public ListNode reverseList(ListNode head) {
        // 如果链表为空，直接返回 null
        if (head == null){
            return null;
        }
        // pre 表示前一个节点，初始为 null
        ListNode pre = null;

        // curr 表示当前正在处理的节点，初始为头节点
        ListNode curr = head;

        // 遍历链表，直到 curr 为 null
        while(curr != null){
            // temp 暂存当前节点的下一个节点，防止断链
            ListNode temp = curr.next;

            // 当前节点的 next 指向前一个节点（反转关键一步）
            curr.next = pre;

            // pre 前移：当前节点成为前一个节点
            pre = curr;

            // curr 前移：处理下一个节点
            curr = temp;
        }
        // pre 最终指向反转后的新头节点
        return pre;
    }
}
