public class Palindrome{
    public static void main(String[] args){
    System.out.print(isPalindrome(54145));
    }
    public static boolean isPalindrome(int number){
    
    int firstDigit = number / 10000;
    int secondDigit = (number % 10000) /1000;
    int thirdDigit = (number % 1000) / 100;
    int fourthDigit = (number % 100) / 10;
    int fifthDigit = number % 10;
    return (firstDigit == fifthDigit) && (secondDigit == fourthDigit);
    }
}
