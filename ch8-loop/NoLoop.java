public class NoLoop {
    public static void main(String[] args) {

        int sum = 0;

        for(int i = 0;i<=100;i++) {
            if (i%2 == 0) {
            IO.println(i);   
            sum = sum + i;
            }
        }
        IO.println("\n sum = "+sum);
        
    }
}