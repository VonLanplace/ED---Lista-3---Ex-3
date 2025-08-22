package controller;

public class Inversion{
  public static String invert(String text){
    return invert(text,text.length()-1);
  }
  public static String invert(String text, int size){
    if(0 > size) return "";
    return text.substring(size,size+1) +invert(text,size-1) ;
  }
}
