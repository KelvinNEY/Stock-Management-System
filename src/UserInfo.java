import java.util.Scanner;

public class UserInfo {

    private String name;
    private String userID;

    public void inputName(Scanner sc) {
        System.out.print("Enter full name: ");
        name = sc.nextLine();
        generateUserID();
    }

    private void generateUserID() {

        if(name.contains(" ")) {
            String[] parts = name.split(" ");
            String first = parts[0];
            String last = parts[parts.length - 1];

            userID = first.substring(0,1).toUpperCase() + last;
        } else {
            userID = "guest";
        }
    }

    public String getUserID() { 
    	return userID; 
    }
    public String getName() { 
    	return name; 
    }

    public void inputName(String name) {
        this.name = name;
        generateUserID();
    }

	
}