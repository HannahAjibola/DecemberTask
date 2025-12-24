public class DivideChecker{
    public static void main(String[] args){
    System.out.print(divide(4,0));
    }
    public static float divide(int number, int num){
        if (num == 0){
            return 0;
    }else{
        return number / num;
        }
    }
}
