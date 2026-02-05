package acsse.csc2a;
/**
 * Converts messages to Morse code and Morse code to messages.
 * @author Sifisokuhle Mavundla
 */

public class MorseCodeConverter{
	
	private String message;
	private String morseCode;
	private final String[] text ={"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M",
                       "N", "O", "P", "Q", "R", "S", "T", "U", "V", "X", "Y", "W", "Z",
                       "1", "2", "3", "4", "5", "6", "7", "8", "9", "0"};
					   
	private final String[] morse ={".-", "-...", "-.-.", "-..", ".", "..-.", "--.", "....", "..",
                        ".---", "-.-", ".-..", "--", "-.", "---", ".--.", "--.-", ".-.",
                        "...", "-", "..-", "...-", ".--", "-..-", "-.--", "--..", ".----",
                        "..---", "...--", "....-", ".....", "-....", "--...", "---..",
                        "----.", "-----",};	
  
     /**
     * Converts all characters in the message to uppercase.
     * @param msg The input message
     * @return Uppercase version of the message
     */
	 
private String ToUpper(String msg){
	char[] chars = msg.toCharArray();
        StringBuilder temp = new StringBuilder();
        for (char c : chars) {
            temp.append(Character.toUpperCase(c));
        }
        return temp.toString();
    }	   
	
/**
* Default constructor.
*/	
	public MorseCodeConverter(){
		 message = "";
         morseCode = "";
	}
	
    /**
	*@param msg- encode message into morse code
	@return morse Code
	*/
	public String encode(String msg){
	 message = ToUpper(msg); //Make the message upper case
    //Begin encoding message
     StringBuilder code = new StringBuilder();
        for (int i = 0; i < message.length(); i++) {
            char currentChar = message.charAt(i);
            int index = -1;
            for (int j = 0; j < text.length; j++) {
                if (text[j].charAt(0) == currentChar) {
                    index = j;
                    break;
                }
            }
            if (index != -1) {
                code.append(morse[index]).append(" ");
            }
        }
        morseCode = code.toString().trim();
        return morseCode;
    }
	/**
	*@param mc-decode morse code into message 
	*@return message
	*/
	public String decode(String mc){
		morseCode = mc;
    //Split into substrings
   String[] tokens = mc.split(" ");
        StringBuilder decoded = new StringBuilder();
        for (String token : tokens) {
            int index = -1;
            for (int i = 0; i < morse.length; i++) {
                if (morse[i].equals(token)) {
                    index = i;
                    break;
                }
            }
            if (index != -1) {
                decoded.append(text[index]);
            }
        }
        message = decoded.toString();
        return message;
    }
	
	/**
	* Gets the current message.
	*@return the message
	*/
	public String getMessage(){
		return message;
	}
	/**
	* Gets the current Morse code.
	*@return the morse code 
	*/
	public String getMorseCode(){
		return morseCode;
	}
	
	/**
     * Sets the message.
     * @param msg The new message
     */
	public void setMessage(String msg){
		message=msg;
	}
	
	/**
     * Sets the Morse code.
     * @param mc The new Morse code
     */
	public void setMorseCode(String mc){
		morseCode=mc;
	}
	
}