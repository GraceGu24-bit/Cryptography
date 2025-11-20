
/**
 * Write a description of class DecodeV here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
public class DecodeV
{
    public static void main(String[] args){
        try {
            
            File nameFile = new File("google-10000-english-no-swears.txt");
            Scanner s = new Scanner(nameFile);
            System.out.println("Reading names from file...");
            String cipherText = "Wv chu dusp waf txoisi eidl zboelrve? Ba ml bxjensx px yexsw zohk. Lnmtuw yigk zboelrve wliilr zemilmcbnz. Iym rxtsoe moi lampwyavamhn, tuh mhx hgm bxjsfel oselhd.";
            List<String> words = new ArrayList<>();

            while (s.hasNextLine()) { 
                String keyword = s.nextLine(); 
                words.add(keyword);
                
            }
            
            for(int j = 0; j<words.size(); j++){
            String str = "";
                int key = 0;
                String keyword = words.get(j);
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
          
          String[] curr = str.split(" ");
          int times = 0;
          for(int i = 0; i<curr.length; i++){
              if(!words.contains(curr[i])){
                  times++;
              }
              
              if(times == 10){
                  break;
              }
          }
          
          if(times < 10){
              System.out.println(keyword);
              System.out.println(str);
          }
        }
        
            
            s.close();

        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found.");
            e.printStackTrace();
        }

    }
}