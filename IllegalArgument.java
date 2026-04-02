public class IllegalArgument {
    public static void main(String[] args) {
        try{
            Thread t = new Thread();
            t.setPriority(20);
            System.out.println("Thread Priority: " + t.getPriority());
        } catch (IllegalArgumentException e){
            System.out.println("Illegal Argument");
        }
       
    }
    
}
