first_line = ["On the first day of Christmas", "On the second day of Christmas","On the third day of Christmas", "On the fourth day of Christmas","On the fifth day of Christmas","On the sixth day of Christmas","On the seventh day of Christmas", "On the eight day of Christmas","On the ninth day of Christmas","On the tenth day of Christmas","On the eleventh day of Christmas","On the twelft day of Christmas"]

secondLine = "my true love gave to me";

gift = ["A partridge in a pear tree", "And a partridge in a peer tree","Two turtle doves","Three French hens","Four calling birds", "Five golden rings", "Six geese a-laying","Seven swans a-swimming","Eight maids a-milking","Nine ladies dancing", "Ten lords a-leaping","Eleven pipers piping", "Twelve drummers drumming"]

for count in range(len(first_line)-1):
 match count:
    case 0:
        print(first_line[0]+"\n"+secondLine+"\n"+ gift[0] + "\n")
    case 1:
        print(first_line[1]+"\n"+secondLine+"\n"+ gift[2] + "\n" + gift[1] +"\n")
    case 2:
        print(first_line[2]+"\n"+secondLine+"\n"+ gift[3] + "\n" + gift[2] +"\n" + gift[1] + "\n")
    case 3:
        print(first_line[3]+"\n"+secondLine+"\n"+ gift[4] + "\n" + gift[3] +"\n" + gift[2] + "\n" + gift[1] + "\n")
    case 4:
        print(first_line[4]+"\n"+secondLine+"\n"+ gift[5] + "\n" + gift[4] +"\n" + gift[3] + "\n" + gift[2] + "\n" + gift[1] + "\n")
    case 5:
        print(first_line[5]+"\n"+secondLine+"\n"+ gift[6] + "\n" + gift[5] +"\n" + gift[4] + "\n" + gift[3] + "\n" + gift[2] + "\n" + gift[1] + "\n")
    case 6:
        print(first_line[6]+"\n"+secondLine+"\n"+ gift[7] + "\n" + gift[6] +"\n" + gift[5] + "\n" + gift[4] + "\n" + gift[3] + "\n" + gift[2] + "\n" + gift[1] + "\n")
    case 7:
        print(first_line[7]+"\n"+secondLine+"\n"+ gift[8] + "\n" + gift[7] +"\n" + gift[6] + "\n" + gift[5] + "\n" + gift[4] + "\n" + gift[3] + "\n" + gift[2] + "\n" + gift[1] + "\n")
    case 8:
        print(first_line[8]+"\n"+secondLine+"\n"+ gift[9] + "\n" + gift[8] +"\n" + gift[7] + "\n" + gift[6] + "\n" + gift[5] + "\n" + gift[4] + "\n" + gift[3] + "\n" + gift[2] + "\n" + gift[1] + "\n")
    case 9: 
        print(first_line[9]+"\n"+secondLine+"\n"+ gift[10] + "\n" + gift[9] +"\n" + gift[8] + "\n" + gift[7] + "\n" + gift[6] + "\n" + gift[5] + "\n" + gift[4] + "\n" + gift[3] + "\n" + gift[2] + "\n" + gift[1] + "\n")
    case 10:
        print(first_line[10]+"\n"+secondLine+"\n"+ gift[11] + "\n" + gift[10] +"\n" + gift[9] + "\n" + gift[8] + "\n" + gift[7] + "\n" + gift[6] + "\n" + gift[5] + "\n" + gift[4] + "\n" + gift[3] + "\n" + gift[2] + "\n" + gift[1] + "\n")
    case 11:
        print(first_line[11]+"\n"+secondLine+"\n"+ gift[12] + "\n" + gift[11] +"\n" + gift[10] + "\n" + gift[9] + "\n" + gift[8] + "\n" + gift[7] + "\n" + gift[6] + "\n" + gift[5] + "\n" + gift[4] + "\n" + gift[3] + "\n" + gift[2] + "\n" + gift[1] + "\n")
