class MyQueue {
   private Stack<Integer> is;
   private Stack<Integer> os;

    public MyQueue() {
        is=new Stack<>();
        os=new Stack<>();
    }
    
    public void push(int x) {
        is.push(x);
    }
    
    public int pop() {
        shifts();
        return os.pop();
    }
    
    public int peek() {
        shifts();
        return os.peek();
        
    }
    
    public boolean empty() {
        return is.isEmpty() && os.isEmpty();
    }
     private void shifts(){
           if(os.isEmpty()){
            while(!is.isEmpty()){
                os.push(is.pop());
            }
        }
     }       
        
    }


/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */