# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def reverseBetween(self, head: Optional[ListNode], p: int, q: int) -> Optional[ListNode]:
        
        if p == q:
            return head
        
        current = head
        prev = None
        i=0
        while i < p-1 and current is not None:
            prev = current
            current = current.next
            i+=1
        
        lastofprev = prev
        lastofcurr = current
        
        for i in range(0 , q-p+1):
            if current is not None:
                nextnode = current.next
                current.next = prev
                prev = current
                current = nextnode
        
        if lastofprev is not None:
            lastofprev.next = prev
        else:
            head = prev
            
        lastofcurr.next = current
        
        return head
        
        
        