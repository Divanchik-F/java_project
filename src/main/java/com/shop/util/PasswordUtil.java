package com.shop.util;
import org.mindrot.jbcrypt.BCrypt;


public class PasswordUtil {
    
  
    public static String hashPassword(String parent) 
    { return BCrypt.hashpw( parent,  BCrypt.gensalt()); }
    


    public static boolean checkPassword(String parent, String hashed) {
        try {
            return BCrypt.checkpw( parent, hashed);
        } 
        catch (Exception e) {return false; }

    }

}
