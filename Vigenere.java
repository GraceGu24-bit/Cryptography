
/**
 * Write a description of class Vigenere here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Vigenere
{
    public static void main(String[] args){
        String b = encode("ATTACK AT DAWN", "LEMON"); //encoding attack at dawn with lemon
        System.out.println(b); 
        System.out.println(decode(b, "LEMON")); //decoding to prove the encoded attack at dawn to prove it works
    
    }
    
    public static String encode(String plainText, String keyword) {
        String str = "";  //the new string
        int key = 0; //keep track of which character in the keyword is being used
        for(int i = 0; i<plainText.length(); i++){ //looping through each character in the text
            if(Character.isLetter(plainText.charAt(i))){//if the character is a letter
                if((int) plainText.charAt(i) >= 97){ //if lower case letter
                //get the character in the keyword to encode with
                //turning it into a key
                //finding the new character 
                  str+= (char) ( ( (plainText.charAt(i) - 'a') + (int) keyword.charAt(key%keyword.length())-97) % 26 + 'a');
                }else{ //if upper case letter
                  str+= (char) ( ( (plainText.charAt(i) - 'A') + (int) keyword.charAt(key%keyword.length())-65) % 26 + 'A');
                }
                
                key++;
            }else{ //if not a letter, add to string without changing it
                str += plainText.charAt(i);
            }
        }
        
    return str;
    }

    //the same as encoding, but using the reverse key of 26-key
    public static String decode(String cipherText, String keyword) {
         String str = "";
        int key = 0;
        for(int i = 0; i<cipherText.length(); i++){
            if(Character.isLetter(cipherText.charAt(i))){
                if((int) cipherText.charAt(i) >= 97){
                  str+= (char) ( ( (cipherText.charAt(i) - 'a') - ((int) keyword.charAt(key%keyword.length())-97) + 26) % 26 + 'a');
                }else{
                  str+= (char) ( ( (cipherText.charAt(i) - 'A') - ((int) keyword.charAt(key%keyword.length())-65) + 26) % 26 + 'A');
                }
                
                key++;
            }else{
                str += cipherText.charAt(i);
            }
        }
    return str;
    }

}