class Node {
    String url;
    Node prev;
    Node next;
    Node(String value){
        this.url = value;
        this.prev = null;
        this.next = null;
    }
}
class BrowserHistory {
    Node current;
    public BrowserHistory(String homepage) {
        Node newNode = new Node(homepage);
        current = newNode;
    }
    
    public void visit(String url) {
        Node newNode = new Node(url);
        current.next = newNode;
        newNode.prev = current;
        current = current.next;
    }
    
    public String back(int steps) {
        for(int i=0;i<steps;i++)
        {
            if(current.prev==null){
                break;
            }else{
                current = current.prev;
            }
        }
        return current.url;
    }
    
    public String forward(int steps) {
        for(int i=1;i<=steps;i++)
        {
            if(current.next == null){
                break;
            }else{
                current = current.next;
            }
        }
        return current.url;
    }
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */