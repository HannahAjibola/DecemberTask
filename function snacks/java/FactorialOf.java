public class FactorialOf{
    public static void main(String[] args){
    System.out.print(isFactorial(5));

    }
    public static long isFactorial(int number){
        int counter = 1;
    for(int count = 1; count <= number; count++){
            counter *= count;
        }
        return counter++;
    }
}
