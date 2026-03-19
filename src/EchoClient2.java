import java.io.*;


/**
 * This module contains the presentaton logic of an Echo Client.
 * @author M. L. Liu
 */
public class EchoClient2 {
   static final String endMessage = ".";
   public static void main(String[] args) {
      InputStreamReader is = new InputStreamReader(System.in);
      BufferedReader br = new BufferedReader(is);
      try {
         System.out.println("Welcome to the Echo client.\n" +
            "What is the name of the server host?");
         String hostName = br.readLine();
         if (hostName.length() == 0) // if user did not enter a name
            hostName = "localhost";  //   use the default host name
         System.out.println("What is the port number of the server host?");
         String portNum = br.readLine();
         if (portNum.length() == 0)
            portNum = "7";          // default port number
         EchoClientHelper2 helper = 
            new EchoClientHelper2(hostName, portNum);


         boolean done = false;
         boolean loggedIn = false;
         String message, echo;
         while (!done) {

             if(!loggedIn){
                 System.out.println("Please login first by using the command: LOGIN *username*");
                 message = br.readLine();
             }else {
                 System.out.println("Enter a line to receive an echo "
                         + "from the server, or a single period to quit.");
                 message = br.readLine();


                 if ((message.trim()).equals(endMessage) || message.trim().equals("LOGOUT")) {
                     done = true;
                     helper.done();
                 }

                 if (message.trim().equals("DOWNLOAD_ALL")) {
                     System.out.printf("Downloading all messages from the server...\n");
                     echo = helper.getEcho(message);

                     while (!echo.equals("DOWNLOAD_ALL_OK")) {
                         System.out.println(echo);
                         echo = helper.receiveOnly();
                     }
                     System.out.println("Download complete.");
                 } else {
                     echo = helper.getEcho(message);
                     System.out.println(echo);
                 }
             }
             if(message.trim().startsWith("LOGIN")){
                 echo = helper.getEcho(message);
                 if(echo.equals("LOGIN_OK")){
                     System.out.println("Login successful.");
                     loggedIn = true;
                 } else {
                     System.out.println("Login failed. no such user.");
                 }

             }
          } // end while
      } // end try  
      catch (Exception ex) {
         ex.printStackTrace( );
      } //end catch
   } //end main
} // end class
