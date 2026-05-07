package spyGame;

// Data, klassen beskriver bara datan

public class Message {
	
	private String sender;
	private String receiver;
	private String content;
	private MessageType type;
	
	public Message(String sender, String receiver, String content, MessageType type) {
		this.sender = sender;
		this.receiver = receiver;
		this.content = content;
		this.type = type;
		
	}
	public MessageType getType() {
		return type;
	}
	public String getSender() {
		return sender;
	}
	public String getReceiver() {
		return receiver;
	}
	public String getContent() {
		return content;
	}
}
