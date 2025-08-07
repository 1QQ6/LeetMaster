package leetcode_listnode;

import java.util.HashMap;

/**
 * 请你设计并实现一个满足  LRU (最近最少使用) 缓存 约束的数据结构。
 * 实现 LRUCache 类：
 * LRUCache(int capacity) 以 正整数 作为容量 capacity 初始化 LRU 缓存
 * int get(int key) 如果关键字 key 存在于缓存中，则返回关键字的值，否则返回 -1 。
 * void put(int key, int value) 如果关键字 key 已经存在，则变更其数据值 value ；如果不存在，则向缓存中插入该组 key-value 。如果插入操作导致关键字数量超过 capacity ，则应该 逐出 最久未使用的关键字。
 * 函数 get 和 put 必须以 O(1) 的平均时间复杂度运行。
 *
 *
 *
 * 示例：
 *
 * 输入
 * ["LRUCache", "put", "put", "get", "put", "get", "put", "get", "get", "get"]
 * [[2], [1, 1], [2, 2], [1], [3, 3], [2], [4, 4], [1], [3], [4]]
 * 输出
 * [null, null, null, 1, null, -1, null, -1, 3, 4]
 *
 * 解释
 * LRUCache lRUCache = new LRUCache(2);
 * lRUCache.put(1, 1); // 缓存是 {1=1}
 * lRUCache.put(2, 2); // 缓存是 {1=1, 2=2}
 * lRUCache.get(1);    // 返回 1
 * lRUCache.put(3, 3); // 该操作会使得关键字 2 作废，缓存是 {1=1, 3=3}
 * lRUCache.get(2);    // 返回 -1 (未找到)
 * lRUCache.put(4, 4); // 该操作会使得关键字 1 作废，缓存是 {4=4, 3=3}
 * lRUCache.get(1);    // 返回 -1 (未找到)
 * lRUCache.get(3);    // 返回 3
 * lRUCache.get(4);    // 返回 4
 */

public class LRUCache {
    // 缓存容量
    int capacity;
    // 虚拟头节点（不存实际数据）
    ListNode head;
    // 虚拟尾节点（不存实际数据）
    ListNode tail;

    // 双向链表节点定义
    static class ListNode {
        int key;
        int value;
        ListNode pre;
        ListNode next;

        public ListNode(int key, int value) {
            this.key = key;
            this.value = value;
            this.pre = null;
            this.next = null;
        }
    }

    // 哈希表，用于通过 key 快速查找对应节点
    HashMap<Integer, ListNode> hashMap = new HashMap<>();

    // 构造函数，初始化容量和虚拟头尾节点
    public LRUCache(int capacity) {
        this.capacity = capacity;

        // 创建虚拟头尾节点，用于简化插入和删除逻辑
        this.head = new ListNode(-1, -1);
        this.tail = new ListNode(-1, -1);

        // 初始化双向链表结构
        head.next = tail;
        tail.pre = head;
    }

    // 获取缓存中的值，如果存在则更新为最近使用
    public int get(int key) {
        if (!hashMap.containsKey(key)) {
            // 不存在
            return -1;
        }
        // 找到节点
        ListNode listNode = hashMap.get(key);
        // 从原位置移除
        removeNode(listNode);
        // 插入到头部（表示最近使用）
        addHeadNode(listNode);
        return listNode.value;
    }

    // 插入或更新缓存数据
    public void put(int key, int value) {
        if (hashMap.containsKey(key)) {
            // 如果已存在，更新值并移到头部
            ListNode listNode = hashMap.get(key);
            listNode.value = value;
            removeNode(listNode);
            addHeadNode(listNode);
        } else {
            // 不存在则新建节点，插入头部
            ListNode listNode = new ListNode(key, value);
            hashMap.put(key, listNode);
            addHeadNode(listNode);

            // 如果超出容量，删除尾部节点（最近最少使用）
            if (hashMap.size() > capacity) {
                // 移除 LRU 节点
                ListNode tail = removeTailNode();
                // 从 map 中删除对应 key
                hashMap.remove(tail.key);
            }
        }
    }

    // 从链表中移除一个节点
    public void removeNode(ListNode listNode) {
        listNode.pre.next = listNode.next;
        listNode.next.pre = listNode.pre;
    }

    // 移除尾节点（最近最少使用）
    public ListNode removeTailNode() {
        // 找到最后一个真实节点
        ListNode tailNode = tail.pre;
        // 移除它
        removeNode(tailNode);
        return tailNode;
    }

    // 把节点添加到链表头部（表示最近使用）
    public void addHeadNode(ListNode node) {
        node.pre = head;
        node.next = head.next;
        head.next.pre = node;
        head.next = node;
    }

    // main 方法用于测试 LRUCache 功能
    public static void main(String[] args) {
        // 创建一个容量为 2 的 LRU 缓存
        LRUCache cache = new LRUCache(2);

        // 添加两个键值对
        // 缓存：1
        cache.put(1, 1);
        // 缓存：2 -> 1
        cache.put(2, 2);
        // 输出 1，缓存变为：1 -> 2
        System.out.println(cache.get(1));
        // 插入 3，淘汰最旧的 2，缓存变为：3 -> 1
        cache.put(3, 3);
        // 输出 -1，因为 2 被淘汰了
        System.out.println(cache.get(2));
        // 插入 4，淘汰最旧的 1，缓存变为：4 -> 3
        cache.put(4, 4);
        // 输出 -1，因为 1 被淘汰
        System.out.println(cache.get(1));
        // 输出 3
        System.out.println(cache.get(3));
        // 输出 4
        System.out.println(cache.get(4));
    }
}

