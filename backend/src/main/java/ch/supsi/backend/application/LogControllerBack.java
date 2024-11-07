package ch.supsi.backend.application;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import ch.supsi.backend.domain.LogModelBack;

import java.util.ArrayList;

public class LogControllerBack {

    private static LogControllerBack myself;
    private final LogModelBack logModelBack;

    public static LogControllerBack getInstance() {
        if (myself == null) {
            myself = new LogControllerBack();
        }
        return myself;
    }

    public LogControllerBack() {
        this.logModelBack = LogModelBack.getInstance();
    }

    public void addMessage(String message) {
        LocalDateTime myObj = LocalDateTime.now();  // Use LocalDateTime instead of LocalTime
        DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        String formattedDate = myObj.format(myFormatObj);  // This works with LocalDateTime
        logModelBack.addMessage("["+formattedDate+"]" + " " + message);
    }

    public ArrayList<String> getMessagesList(){
        return logModelBack.getMessagesList();
    }
}
