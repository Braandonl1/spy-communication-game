package spyGame;

public class Mission {

	private String description;
	private String choice1;
	private String choice2;
	private String correctChoice;
	
	public Mission(String description, String choice1, String choice2, String correctChoice) {
		this.description = description;
		this.choice1 = choice1;
		this.choice2 = choice2;
		this.correctChoice = correctChoice;
	}
	public String getDescription() {
		return description;
	}
	public String getChoice1() {
		return choice1;
	}
	public String getChoice2() {
		return choice2;
	}
	public String getCorrectChoice() {
		return correctChoice;
	}
}
