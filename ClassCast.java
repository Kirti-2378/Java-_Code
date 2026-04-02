public class ClassCast {
    public static void main(String[] args) {
        try{
            Object obj = "Hello";
            Integer num = (Integer) obj;
            System.out.println(num);
        } catch (ClassCastException e){
            System.out.println("It has classcast object");
        }
    }    
}
