
import java.util.Scanner;

public class Main
{

    private static boolean isLongEnough;
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
	 
		String password;
		 
		System.out.print("Enter a password: ");
		password = input.nextLine();
                
                
                //call the new method boolean isLongEnough = checkLength(password);
                  if(isLongEnough) {
                  System.out.println("password isLongEnough.");
                  }else{
                      System.out.println("password is too short.");
                  }
                  //Store user details(like a chat account)
                  //Ask user for login details
                  //Convert to international format 
                  
                 //Flags
		boolean isLongEnough = false;
		boolean hasNumber = false;
		boolean hasUpperCase = false;
		boolean hasSpecialCase = false;
		
		//Flag1
		isLongEnough = password.length() >=8;
		//Other Flags 
		
		if(isLongEnough==true){
		    System.out.println("password is valid");
		}
	    else{
	        System.out.println("password is Not valid");

                }
	}
}

   

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in); 
		
		//Store user details(like a chat account)
		String savedUsername = ("Goodday Mr/Mrs" + "savedUsername");
		String savedPassword = "15578";
		String savedPhone = "+278215547687";
		
		//Ask user for login details
		System.out.println("Enter username: ");
		String username = input.nextLine();
		System.out.println("Enter password: ");
		String password = input.nextLine();
		System.out.println("Enter phone number (e.g. 082...): ");
		String phone = input.nextLine();
		System.out.println("Welcome " + username);
		String Welcome = input.nextLine();
		
		
		//Convert to international format 
		String internationalPhone = "+27" + phone.substring(1);
		
		//check login
		if
		(username.equals(savedUsername) && password.equals(savedPassword) && internationalPhone.equals(savedPhone)){
		    System.out.println("\n^ Login successful!");
		    System.out.println("Welcome " + username);
		  
		}else {
		    System.out.println("\n Login successful!");
		    System.out.println("correct details.");
		}
		input.close();
	}

		
	
