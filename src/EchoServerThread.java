/**
 * This module is to be used with a concurrent Echo server.
 * Its run method carries out the logic of a client session.
 * @author M. L. Liu
 */

class EchoServerThread implements Runnable {
   static final String endMessage = ".";
   MyStreamSocket myDataSocket;

   EchoServerThread(MyStreamSocket myDataSocket) {
      this.myDataSocket = myDataSocket;
   }
 
   public void run( ) {

      boolean done = false;
      boolean logggedIn = false;
      String message;


      try {
         while (!done) {
             message = myDataSocket.receiveMessage();


             /**/
             System.out.println("message received: " + message);
             /**
              * trimmed the message here to reduce the number of unnecessary trim function calls
              *
              */
             String TrimmedMessage = message.trim();

             if (TrimmedMessage.startsWith("LOGIN")) {
                 String username = TrimmedMessage.replaceFirst("LOGIN", "").trim();
                 if (EchoServer3.users.contains(username)) {
                     myDataSocket.sendMessage("LOGIN_OK");
                     logggedIn = true;
                     continue;
                 }
             }

             if (logggedIn == true) {


                 if (TrimmedMessage.equals(endMessage) || TrimmedMessage.equals("LOGOUT")) {
                     //Session over; close the data socket.
                     /**/
                     System.out.println("Session over.");
                     myDataSocket.close();
                     done = true;
                 } //end if


                 else {

                     if (TrimmedMessage.contains("UPLOAD")) {
                         String content = TrimmedMessage.replaceFirst("UPLOAD", "").trim();
                         EchoServer3.messageStore.add(content);
                         myDataSocket.sendMessage("UPLOAD_OK");

                     } else if (TrimmedMessage.equals("DOWNLOAD_ALL")) {
                         int i = 0;
                         String messages = "";
                         for (String content : EchoServer3.messageStore) {
                             i++;
                             messages = messages + "Message " + i + ": " + content + "\n";
                         }
                         myDataSocket.sendMessage(messages + "DOWNLOAD_ALL_OK");
                     }else if(TrimmedMessage.startsWith("DOWNLOAD_SINGLE")) {
                          try {
                              String messageIDStr = TrimmedMessage.replaceFirst("DOWNLOAD_SINGLE", "").trim();
                              int targetID = Integer.parseInt(messageIDStr);
                              boolean found = false;
                              int i = 0;

                              synchronized(EchoServer3.messageStore) {
                                  for (String content : EchoServer3.messageStore) {
                                      i++;
                                      if (i == targetID) {
                                          myDataSocket.sendMessage("FOUND: " + content);
                                          found = true;
                                          break;
                                      }
                                  }
                              }

                              if (!found) {
                                  myDataSocket.sendMessage("ERROR: Message ID " + targetID + " not found.");
                              }
                          } catch (NumberFormatException e) {
                              myDataSocket.sendMessage("ERROR: Please provide a valid message index number");
                          }
                      } else {
                         myDataSocket.sendMessage(message);
                     }
                 }
             }else {
                 myDataSocket.sendMessage("Login first by typing: LOGIN *your username*");
             }
         }//end while !done
        }// end try
        catch (Exception ex) {
           System.out.println("Exception caught in thread: " + ex);
        } // end catch
   } //end run
} //end class 
