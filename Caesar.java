
/**
 * Write a description of class Caesar here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Caesar
{
    public static void main(String[] args){
        String b = "roblox";
        b = encode("roblox", 5); //encoding roblox
        System.out.println(b);
        System.out.println(decode(b, 5)); //decoding the encoded roblox to prove the code works
        
    }
    
    public static String encode(String plainText, int key) {
        String str = "";
        for(int i = 0; i<plainText.length(); i++){ //looping through each letter of the original text
            if(Character.isLetter(plainText.charAt(i))){ //if the character is a letter
                if(plainText.charAt(i) >= 97){ //if lower case
                    str+= (char) ( ( (plainText.charAt(i) - 'a') + key) % 26 + 'a'); //move to the key while making sure the alphabet loops back and add the encoded letter to the string
                }else{ //if upper case
                    str+= (char) ( ( (plainText.charAt(i) - 'A') + key) % 26 + 'A'); 
                }
            }else{ //if the character is not a letter
                str += plainText.charAt(i); //don't encode, add directly
            }
        }
        
    return str;
    }
    
    //the same as the encoding method, but using the reverse key, which is 26 - key
    public static String decode(String cipherText, int key) {
        
    String str = "";
    
        for(int i = 0; i<cipherText.length(); i++){
            if(Character.isLetter(cipherText.charAt(i))){
                if(cipherText.charAt(i) >= 97){
                    str+=(char) ( ( (cipherText.charAt(i) - 'a') - key + 26) % 26 + 'a');
                }else{
                    str+=(char) ( ( (cipherText.charAt(i) - 'A') - key + 26) % 26 + 'A');
                }
            }else{
                str += cipherText.charAt(i);
            }
        }
        
    return str;
    }


}