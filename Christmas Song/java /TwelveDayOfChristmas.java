public class TwelveDayOfChristmas{
    public static void main(String[] args){  
    String[] firstLine  = {"On the first day of Christmas", "On the second day of Christmas","On the third day of Christmas", "On the fourth day of Christmas","On the fifth day of Christmas","On the sixth day of Christmas","On the seventh day of Christmas", "On the eight day of Christmas","On the ninth day of Christmas","On the tenth day of Christmas","On the eleventh day of Christmas","On the twelft day of Christmas"};

String[] gift = {"A partridge in a pear tree", "And a partridge in a peer tree","Two turtle doves",
"Three French hens","Four calling birds", "Five golden rings", "Six geese a-laying","Seven swans a-swimming","Eight maids a-milking","Nine ladies dancing", "Ten lords a-leaping","Eleven pipers piping", "Twelve drummers drumming"};

String secondLine = "My true love gave to me";



for(int count = 0;count < firstLine.length; count--){
    switch(count){
    case 0:System.out.print(firstLine[0]+"\n"+secondLine+"\n"+ gift[0] + "\n");

    case 1:
    System.out.println("\n" + firstLine[1]+"\n"+secondLine+"\n"+ gift[2]+"\n"+ gift[1]);

    case 2:
    System.out.println("\n" + firstLine[2]+"\n"+secondLine+"\n"+ gift[3]+"\n"+ gift[2] +"\n" + gift[1]);

    case 3:
    System.out.println("\n" + firstLine[3]+"\n"+secondLine+"\n"+ gift[4]+"\n"+ gift[3] +"\n" + gift[2] + "\n" + gift[1] +"\n");

    case 4:
    System.out.println("\n" + firstLine[4]+"\n"+secondLine+"\n"+ gift[5]+"\n"+ gift[4] +"\n" + gift[3] + "\n" + gift[2] + gift[1] +"\n");

    case 5:
    System.out.println("\n" + firstLine[5]+"\n"+secondLine+"\n"+ gift[6]+"\n"+ gift[5] +"\n" + gift[4] + "\n" + gift[3] + "\n" + gift[2] + "\n" + gift[1] +"\n");

     case 6:
    System.out.println("\n" + firstLine[6]+"\n"+secondLine+"\n"+ gift[7]+"\n"+ gift[6] +"\n" + gift[5] + "\n" + gift[4] + "\n" + gift[3] + "\n" + gift[2] + gift[1] +"\n");
        
     case 7:
    System.out.println("\n" + firstLine[7]+"\n"+secondLine+"\n"+ gift[8]+"\n"+ gift[7] +"\n" + gift[6] + "\n" + gift[5] + "\n" + gift[4] + "\n" + gift[3] +"\n" + gift[2] + "\n" + gift[1] +"\n");

    case 8:
    System.out.println("\n" + firstLine[8]+"\n"+secondLine+"\n"+ gift[9]+"\n"+ gift[8] +"\n" + gift[7] + "\n" + gift[6] + "\n" + gift[5] + "\n" + gift[4] + "\n" + gift[3] +"\n" + gift[2] + "\n" + gift[1] +"\n");

    case 9:
    System.out.println("\n" + firstLine[9]+"\n"+secondLine+"\n"+ gift[10]+"\n"+ gift[9] +"\n" + gift[8] + "\n" + gift[7] + "\n" + gift[6] + "\n" + gift[5] + "\n" + gift[4] +"\n" + gift[3] + "\n" + gift[2] +"\n" + gift[1] +"\n");

    case 10:
    System.out.println("\n" + firstLine[10]+"\n"+secondLine+"\n"+ gift[11]+"\n"+ gift[10] +"\n" + gift[9] + "\n" + gift[8] + "\n" + gift[7] + "\n" + gift[6] + "\n" + gift[5] +"\n" + gift[4] + "\n" + gift[3] +"\n" + gift[2] + "\n" + gift[1] + "\n");

    case 11:
    System.out.println("\n" + firstLine[11]+"\n"+secondLine+"\n"+ gift[12]+"\n"+ gift[11] +"\n" + gift[10] + "\n" + gift[9] + "\n" + gift[8] + "\n" + gift[7] + "\n" + gift[6] +"\n" + gift[5] + "\n" + gift[4] +"\n" + gift[3] + "\n" + gift[2] + "\n" + gift[1] + "\n");
    }

}
                     
    }
}
