public class FactorOf{
    public static void main(String[] args){
    System.out.print(isFactor(10));

    }
    public static int isFactor(int number){
        int counter = 0;
        for(int count = 1; count <= number;count++){
            if (number % count == 0){
                counter++;                
                }
               
            }    
      return counter;   
    }  
}
