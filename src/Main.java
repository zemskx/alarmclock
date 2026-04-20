import java.io.File;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    public static void main(String [] args){

        Scanner scanner = new Scanner(System.in);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("H:m:s");
        LocalTime alarmTime = null;
        String filePath = "src/coldplay.wav";

        while(alarmTime == null){
            try{
                System.out.print("enter an alarm time (hours/min/secs): ");
                String input = scanner.nextLine();

                alarmTime = LocalTime.parse(input, formatter);
                System.out.println("alarm set for " + alarmTime);
            }
            catch(DateTimeParseException e){
                System.out.println("invalid format");
            }
        }

        AlarmClock alarmclock = new AlarmClock(alarmTime, filePath, scanner);
        Thread alarmThread = new Thread(alarmclock);
        alarmThread.start();
    }


}
