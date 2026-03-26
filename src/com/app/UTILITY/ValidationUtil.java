package com.app.UTILITY;
public class ValidationUtil {
    public static boolean isValidEmail(String e){return e!=null&&e.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");}
    public static boolean isValidPhone(String p){return p!=null&&p.matches("^[6-9][0-9]{9}$");}
    public static boolean isValidPincode(String p){return p!=null&&p.matches("^[0-9]{6}$");}
    public static boolean isNullOrEmpty(String s){return s==null||s.trim().isEmpty();}
    public static boolean isValidPassword(String p){return p!=null&&p.length()>=6;}
    public static boolean isValidName(String n){return n!=null&&n.trim().length()>=2&&n.matches("^[a-zA-Z\\s.]+$");}
    public static String sanitize(String s){return s==null?"":s.replaceAll("[<>\"'%;()&+]","").trim();}
}
