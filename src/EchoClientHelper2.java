import java.net.*;
import java.io.*;
import javax.net.ssl.*;

/**
 * This class is a module which provides the application logic
 * for an Echo client using stream-mode socket.
 * @author M. L. Liu
 */

public class EchoClientHelper2 {

   static final String endMessage = ".";
   private MyStreamSocket mySocket;

   EchoClientHelper2(String hostName,
                     String portNum) throws IOException {
       System.setProperty("javax.net.ssl.trustStore", "src/server.jks");
       System.setProperty("javax.net.ssl.trustStorePassword", "password");
       SSLSocketFactory sf = (SSLSocketFactory) SSLSocketFactory.getDefault();
       SSLSocket secureSocket = (SSLSocket) sf.createSocket(hostName, Integer.parseInt(portNum));
       this.mySocket = new MyStreamSocket(secureSocket);
/**/  System.out.println("Connection request made");
   } // end constructor
	
   public String getEcho( String message) throws SocketException,
      IOException{     
      String echo = "";    
      mySocket.sendMessage( message);
	   // now receive the echo
      echo = mySocket.receiveMessage();
      return echo;
   } // end getEcho

   public void done( ) throws SocketException,
                              IOException{
      mySocket.sendMessage(endMessage);
      mySocket.close( );
   } // end done 

    /**
     * Receive only the message from the server. this is for the stored messages. so that a user does not have to keep hitting the enter button to see the other stored messages.
     *
     *
     */
    public String receiveOnly() throws IOException {
       return mySocket.receiveMessage();

    }
} //end class
