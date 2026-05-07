package spyGame;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Random;
// HQ
//Logik + svar.
//tar emot → tolkar → bestämmer → svarar(backend)
public class Server {
	private static Mission currentMission;
	
	public static void main(String[] args) {
		try {
			System.out.println("Starting server...");
			
			//skapa serverSocket för anslutning
			ServerSocket ss = new ServerSocket (5001);
			System.out.println("ServerSocket started, trying to connect...");
			
			//acceptera
			Socket s = ss.accept();
			System.out.println("Client accpeted");
			
			DataInputStream in = new DataInputStream(s.getInputStream());
			DataOutputStream ut = new DataOutputStream(s.getOutputStream());
			
			while(true) {
			// Läs meddelandet
		
			String rawMessage = in.readUTF();
			System.out.println("Läser meddelandet...");
			
				if(rawMessage.toLowerCase().equals("exit")) {
					break;
				}	
	
			
			
			try {
				Message message = parseMessage(rawMessage);
				//Output 
				String response = handleMessage(message); //kallar min metod som tar hand om respons, writeUTF för skicka
				ut.writeUTF(response);
				ut.flush(); //SKicka meddelande ändå
			} catch (Exception e) {
				String errorResponse = "HQ|UNKNOWN|ERROR|Fel format";
				ut.writeUTF(errorResponse);
				ut.flush();
			}
			
			}
			// stäng socket
			in.close();
			ut.close();
			s.close();
			ss.close();
			
		} catch (Exception e) {
			System.out.println("server error: "+ e);
		} 
	}
	public static String handleMessage (Message message) {
		
		switch(message.getType()) {
		
		case REQUEST: if(currentMission == null) {
			
			Mission mission = randomMission();
			currentMission = mission;
			String content = currentMission.getDescription()+ "\n\n" + "1. "+ currentMission.getChoice1() + "\n" + "2. " + currentMission.getChoice2()+ "\n\n"; //behövs för kunna hämta mission osv.
		
			return message.getReceiver() + "|" + message.getSender() + "|" + MessageType.COMMAND  + "|" + content ; // writeUTF() Skickar data
		
		} else {
			return message.getReceiver() + "|" + message.getSender() + "|" + MessageType.ERROR + "|" + "Du har ett mission redan. ";
		}
		
		case STATUS: return message.getReceiver() + "|" + message.getSender() + "|" + MessageType.STATUS + "|" + "Uppfattat!";
		
		case ACTION: if (currentMission == null) {
		    
			return message.getReceiver() + "|" + message.getSender() + "|" + MessageType.ERROR + "|" + "Du har inget aktivt mission.";
		}
		
		String choice = message.getContent();
		boolean success = choice.equals(currentMission.getCorrectChoice());
		currentMission = null;
		
		
		if(success) {
			return message.getReceiver() + "|" + message.getSender() + "|" + MessageType.SUCCESS + "|" + "Mission lyckades!!";
		} else {
			return message.getReceiver() + "|" + message.getSender() + "|" + MessageType.FAIL + "|" + "Mission misslyckades...";
		}
			
		default:
		    return message.getReceiver() + "|" + message.getSender() + "|" + MessageType.ERROR + "|" + "Okänd meddelandetyp";
	}
		}
		
	private static Mission randomMission() { //metoden gör så vi lägger mission i arrays o ger olika mission
		Mission[] mission = new Mission[3];
		mission[0] = new Mission("Åk till Alpha!","Smyg in ", "Storma ingången ", "1" );
		mission[1]= new Mission("Åk till Japan!","Gå genväg ", "Storma ingången ", "1" );
		mission[2] = new Mission("Åk till slagfält!","Döda fienderna ", "Smyg bakom fienderna ", "2" );
		// så det blir olika mission uppgifter
		Random random = new Random();
		int missionIndex = random.nextInt(mission.length);
		Mission selectedMission = mission[missionIndex];
		return selectedMission;
	}
	
	private static Message parseMessage(String rawMessage) {
		// dela upp stringen
		String[] messageParts = rawMessage.split("\\|", 4);
		
			//hantera felformat
			if(messageParts.length != 4) {
				throw new IllegalArgumentException("Invalid message format");
		}
			try {
			MessageType messageType = MessageType.valueOf(messageParts[2]); // tar messageType 2, 2 är type, detta gör String till enum!
			Message message = new Message(messageParts[0],messageParts[1],messageParts[3], messageType);		
			return message;
			} catch (Exception e) {
				throw new IllegalArgumentException("Invalid message format");
				
			}
  }
}