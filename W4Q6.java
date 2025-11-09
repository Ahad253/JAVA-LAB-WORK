
package week.pkg4;

public class optional1 {
    public static void main (String[] args){
        char c='t';
        if(Character.isLetter(c)){
        if(c=='A'||c=='a'||c=='E'||c=='e'||c=='I'||c=='i'||c=='o'||c=='O'||c=='U'||c=='u'){
            System.out.println(c+" is a vowel");
        }
        else{
            System.out.println(c+" is a consonant");
        }
        }
        else{
            System.out.println(c+" is not an alphabet");
        }
    }
    
}
