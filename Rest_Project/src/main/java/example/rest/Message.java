package example.rest;

import java.time.LocalDate;

public class Message {
	private String content;
	private LocalDate deliveredOn;

	
	public Message() {
		
		content = "Happy new Year";
		deliveredOn = LocalDate.of(2025, 1, 1);
	}

	


	public Message(String content, LocalDate deliveredOn) {
		this.content=content;
		this.deliveredOn=deliveredOn;
		
	}

	/**
	 * @return the content
	 */
	public String getContent() {
		return content;
	}


	/**
	 * @param content the content to set
	 */
	public void setContent(String content) {
		this.content = content;
	}


	/**
	 * @return the deliveredOn
	 */
	public LocalDate getDeliveredOn() {
		return deliveredOn;
	}


	/**
	 * @param deliveredOn the deliveredOn to set
	 */
	public void setDeliveredOn(LocalDate deliveredOn) {
		this.deliveredOn = deliveredOn;
	}

}



