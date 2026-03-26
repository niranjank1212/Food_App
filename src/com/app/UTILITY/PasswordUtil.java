package com.app.UTILITY;
import java.security.MessageDigest;
public class PasswordUtil {
    public static String hashPassword(String password){
        try{
            MessageDigest md=MessageDigest.getInstance("SHA-256");
            byte[] b=md.digest(password.getBytes());
            StringBuilder sb=new StringBuilder();
            for(byte x:b) sb.append(String.format("%02x",x));
            return sb.toString();
        }catch(Exception e){throw new RuntimeException(e);}
    }
    public static boolean verifyPassword(String plain,String hashed){
        return hashPassword(plain).equals(hashed);
    }
}
