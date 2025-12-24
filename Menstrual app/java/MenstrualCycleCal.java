import java.util.Scanner;
public class MenstrualCycleCal{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.print("Welcome to my menstrual cycle web app" + "\n" + "Lets help you unfold details for your menstrual cycle!");

        System.out.println("Enter the length of your menstrual cycle in days:");
        int cycleLength = input.nextInt();

        if(cycleLength < 21 || cycleLength > 40){
            System.out.print("Invalid cycle length! please enter a value between 21 and 40 days");
            return;
        }
        String menstrualType;
        switch(cycleLength){
            case 21,22,23 -> menstrualType = "Short Cycle";
            case 24, 25, 26, 27,28 -> menstrualType = "Regular Cycle";
            case 29, 30, 31, 32, 33 -> menstrualType = "longer Cycle";
        default -> menstrualType = "Irregular or LongerCycles";
        }
    int periodStart = cycleLength - 14;
    int periodEnd = cycleLength - 10;

    System.out.println("\nyour period days are:");
	System.out.println("From day" + periodStart + "to day" + periodEnd + ".");
	System.out.println("Remember,this is a basic estimate; everyone is different!");

	System.out.println("\n Additional information based on cycle types:");
		if (menstrualType.equals("Short Cycle")){
			System.out.println("Short cycle are very common and may have a shorter fertile window");
		
	}else if (menstrualType.equals("Regular Cycle")){
		System.out.println("Regular Cycle typically have a predictable fertile window");
	}else if(menstrualType.equals("Longer Cycle")){
		System.out.println("longer cycle might have a broader  fertile window.");
	}else {
		System.out.println("Irregular or LongerCycles may need closer attenetion! consult a health care professional.");
	}
		
	System.out.println("\n Personalised Advice:");
		if (cycleLength >= 28){
			System.out.println("you have a cycle length that is considered normal.Keep tracks of your fertile days.");
	}else{
		System.out.println("your cycle is shorter than average. Pay attention to any irregularities and consulta doctor if needed.");
	}
	
	System.out.println("\nThank you for using the menstrual cycle calculator app.");

    }
}
