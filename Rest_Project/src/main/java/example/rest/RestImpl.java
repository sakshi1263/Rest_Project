package example.rest;

import java.time.LocalDate;
import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController //marks this class as an implementation class for REST Endpoints
public class RestImpl {
	//END POINT : // do-greet  => RESPONSE "WELCOME TO REST"
	
	@RequestMapping ("/do-greet")  //marks this method as Request Handling Method 
	public String doGreet() {
		return "Welcome to my first REST Demo";
	}
	
	//END POINT :/get-message => Message Object (content, deliveredOn)
	@RequestMapping("/get-message")
	public Message getMessage() {
		return new Message();
		
	}
	
	// END POINT : /get-all-message => Response : Message Objects
	@RequestMapping ("/get-all-messages")
	public List<Message> getAllMessages() {
		Message msg = new Message();
		Message msg2 = new Message ("Bye Bye 2024" , LocalDate.of(2024, 12, 31));
		Message msg3 = new Message("Happy Independence Day",LocalDate.of(2024, 8, 15));
		List<Message> ListOfMessages = List.of(msg,msg2,msg3);
		return ListOfMessages;
		
		
	}

}
	
	
	
	


