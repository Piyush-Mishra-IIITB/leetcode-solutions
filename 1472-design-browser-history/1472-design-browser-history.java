class BrowserHistory {
    public class Node{
        String curr;
        Node prev;
        Node next;
        public Node(String curr){
            this.curr=curr;
            this.prev=null;
            this.next=null;
        }
    }
    Node mov;
    public BrowserHistory(String homepage) {
       Node head=new Node(homepage);
       mov=head;
    }
    
    public void visit(String url) {
        Node n=new Node(url);
        mov.next=null;
        mov.next=n;
        n.prev=mov;
        mov=mov.next;
    }
    
    public String back(int steps) {
        while(mov.prev!=null && steps>0){
            mov=mov.prev;
            steps--;
        }
        if(steps>0 && mov.prev==null){
            return mov.curr;
        }
        return mov.curr;
    }
    
    public String forward(int steps) {
          while(mov.next!=null && steps>0){
            mov=mov.next;
            steps--;
        }
        if(steps>0 && mov.next==null){
            return mov.curr;
        }
        return mov.curr;
    }
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */