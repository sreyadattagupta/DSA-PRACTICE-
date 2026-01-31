public class Main {
   static void unusedMethod(int a ) {
         a = 10;

    
}
    public static void main(String[] args) {
        int a = 5;
        unusedMethod(a);
        System.out.println(a);
    }
}