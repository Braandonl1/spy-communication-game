package spyGame;

import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;
//Agent/spelaren (Frontend)
//Skicka + ta emot
public class Client {
	static String currentMission;
	static int score = 0;
	
	public static void main(String[] args) {
		try {
			// skapa socket
			Socket s = new Socket("Localhost", 5001);
			
			//Skicka data till server
			DataOutputStream data = new DataOutputStream(s.getOutputStream());
			System.out.println("Skicka till server..");
			
			// för att läsa data från serven 
	        DataInputStream br = new DataInputStream(s.getInputStream());
			
			//För läsa inputstream från tangentbord
			BufferedReader read = new BufferedReader(new InputStreamReader(System.in));
			String agentName;
			System.out.println("Läser tangentbord...");
			
			// agent namn
			System.out.println("Ange agentkod: ");
			agentName = read.readLine();
			//repeat tills exit
			while(true) {
			
				showMeny();
				int choice = readChoice(read);
				
				String messageToSend = buildMessageFromChoice(choice, agentName, currentMission);

				if (messageToSend == null) {
				    continue;
				}

				if (messageToSend.equals("exit")) {
				    break;
				}
				
				
				String response = sendAndReceive(data, br, messageToSend);
				handleServerResponse(response);
				
				
			}
			
			// stäng connection
				data.close();
				br.close();
				read.close();
				s.close();
			
			
		} catch(Exception e) {
			System.out.println("Client error: " + e.getMessage());
		}

	}
	public static void handleServerResponse (String rawMessage) {
		try {
		String[] parts = rawMessage.split("\\|",4);
		
		if(parts.length !=4 ) {
			System.out.println("Ogiltigt svar från servern");
			return;
		} 
			MessageType messageType = MessageType.valueOf(parts[2]);
			Message message = new Message(parts[0], parts[1],parts[3],messageType);
			switch(message.getType()) {
			
			case COMMAND:
				System.out.println("=== NYTT UPPDRAG ===");
				System.out.println("Från: " + message.getSender());
				System.out.println("Order: " + message.getContent());
				currentMission = message.getContent();
				break;
				
			
			case SUCCESS:
				System.out.println("=== RESULT ===");
				System.out.println( message.getContent());
				score += 1;
				System.out.println("Score: " + score);
				System.out.println();
				currentMission = null;
			    break;
			
			case FAIL: 
				System.out.println("=== MISSLYCKADES ===");
				System.out.println(message.getContent());
				score -= 1;
				System.out.println("Score: " + score);
				System.out.println();
				currentMission = null;
			    break;
				
			case ERROR:
				System.out.println("ERROR: " + message.getContent());
				break;
				
			default:
				System.out.println(message.getType() + ": " + message.getContent());
			}
		
		} catch(Exception e) {
			System.out.println("Client error" + e);
		}
	}
	private static void showMeny() {
		System.out.println("=== MENY ===");
		System.out.println("1. Request mission \r\n"
				+ "2. Choose option 1 [1] \r\n"
				+ "3. Choose option 2 [2] \r\n"
				+ "4. Exit ");
		System.out.println();
	}
	private static int readChoice(BufferedReader read) throws IOException {
		while(true) {
			
	
		try {
			String choice = read.readLine();
				
				int svar = Integer.parseInt(choice);
				if(svar >= 1 && svar <= 4) {
					return svar;
				} else {
					System.out.println("Välj mellan 1 och 4");
				}
				
			
			
		}  catch (NumberFormatException e) {
		    System.out.println("Skriv ett nummer.");
		}
		
	   }
	}
	private static String buildMessageFromChoice(int choice, String agentName, String currentMission) {
		if(choice ==1) {
			return agentName + "|HQ|REQUEST|Vad är min uppgift?";
			
		} else if (choice == 2) {
			if(currentMission != null) {
				return agentName + "|HQ|ACTION|1";
			} else {
				System.out.println("Du har inget mission!");
				return null;
			}
		    
			
		} else if(choice == 3) {
			if(currentMission != null) {
				return agentName + "|HQ|ACTION|2";
			} else {
				System.out.println("Du har inget mission!");
				return null;
			}
			
			 
		} else if(choice == 4) {
			 return "exit";
			 
		} else {
			return null;
			
		}
	}
	private static String sendAndReceive(DataOutputStream data,DataInputStream br,String messageToSend) throws IOException {
		data.writeUTF(messageToSend);
		String response = br.readUTF();
		return response;
	}

}
