package Resources;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.IOException;

/**
 * Created by Elemental on 1/1/2017.
 */
public class Utils {

    public static String loadFileAsString(String path){
        StringBuilder builder = new StringBuilder();
        try{
            InputStream in = Utils.class.getResourceAsStream(path);
            if (in == null) {
                throw new IllegalStateException("Missing resource: " + path);
            }
            BufferedReader br = new BufferedReader(new InputStreamReader(in));
            String line;
            while((line = br.readLine()) !=null){
                builder.append(line + "\n");
            }
            br.close();
        }catch(IOException e){
            e.printStackTrace();
        }
        return builder.toString();
    }

    public static int parseInt(String number){
        try{
            return Integer.parseInt(number);
        }catch(NumberFormatException e){
            e.getStackTrace();
            return 0;
        }
    }



}
