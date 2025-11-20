
/**
 * Write a description of class DecodeC here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class DecodeC
{
    public static void main(String[] args){
        String cipherText = "Migyncgym cn cm nby jyijfy hi ihy wuh cguachy uhsnbcha iz qbi xi nby nbcham hi ihy wuh cguachy.";
        
       for(int key = 0; key<=26; key++){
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
        
        System.out.println(str);
    }
    
    System.out.println("Key is 20");
    
}
}