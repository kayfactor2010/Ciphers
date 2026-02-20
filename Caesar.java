import java.util.HashMap;
/**
 * A class that implements the Caesar cipher 
 * This also inherits from the MonoAlphaSubstitution class
 */
public class Caesar extends MonoAlphaSubstitution {
    public static String theString;

    char[] alphaL = {'a','b','c','d','e','f','g','h','i','j','k','l','m','n','o','p','q','r','s','t','u','v','w','x','y','z','a','b','c','d','e','f','g','h','i','j','k','l','m','n','o','p','q','r','s','t','u','v','w','x','y','z'};
    char[] alphaU = {'A','B','C','D','E','F','G','H','I','J','K','L','M','N','O','P','Q','R','S','T','U','V','W','X','Y','Z','A','B','C','D','E','F','G','H','I','J','K','L','M','N','O','P','Q','R','S','T','U','V','W','X','Y','Z'};
    /**
     * The empty constructor for Caesar
     */
    public Caesar () {
    
    }

    /**
     * The Caesar constructor with a shift number
     * @param shiftNum
     */
    public Caesar (int shiftNum) {
        this(getStringE(shiftNum));
    }   
    /**
     * An additional constructor which takes a more convenient parameter
     * Is accessed by the constructor above
     * It allows then access the constructor of the super class MonoAlphaSubstitution
     * @param str1
     */
    public Caesar (String str1) {
        super(str1);
    }
    static char[] theNormalCharArray = new char[104];

    /**
     * A method that calculates the string to be used within the super class constructor 
     * @param num
     * @return the string for MonoAlphaSubstitution
     */
    private static String getStringE(int num) {
        char[] alphaL = {'a','a','b','b','c','c','d','d','e','e','f','f','g','g','h','h','i','i','j','j','k','k','l','l','m','m','n','n','o','o','p','p','q','q','r','r','s','s','t','t','u','u','v','v','w','w','x','x','y','y','z','z','a','a','b','b','c','c','d','d','e','e','f','f','g','g','h','h','i','i','j','j','k','k','l','l','m','m','n','n','o','o','p','p','q','q','r','r','s','s','t','t','u','u','v','v','w','w','x','x','y','y','z','z'};
        char[] alphaU = {'A','A','B','B','C','C','D','D','E','E','F','F','G','G','H','H','I','I','J','J','K','K','L','L','M','M','N','N','O','O','P','P','Q','Q','R','R','S','S','T','T','U','U','V','V','W','W','X','X','Y','Y','Z','Z','A','A','B','B','C','C','D','D','E','E','F','F','G','G','H','H','I','I','J','J','K','K','L','L','M','M','N','N','O','O','P','P','Q','Q','R','R','S','S','T','T','U','U','V','V','W','W','X','X','Y','Y','Z','Z'};
    
        int theShift = (num+12224) % 26;
        int normalShift = num;
        char[] theCharArray = new char[104];
  
        for (int i=0; i<52; i=i+2) {
  
            theCharArray[i] = alphaL[i];
   
            theCharArray[i+1] = alphaL[(i+(2*theShift))];

            theNormalCharArray[i] = alphaL[i];

            theNormalCharArray[i+1] = alphaL[(i+(2*normalShift))];
        }
        char[] aCharArray = theCharArray;
  
        String cRev = "";
        String c = new String(aCharArray);
        for (int k=0; k<c.length(); k++) {
            char ch = c.charAt(k);
            cRev = ch + cRev;
        }
        c = c.trim();
        cRev = cRev.trim();


        for (int i=0; i<52; i=i+2) {
        
            theCharArray[52+i] = alphaU[i];
          
            theCharArray[53+i] = alphaU[(i+theShift)];

            theNormalCharArray[52+i] = alphaU[i];

            theNormalCharArray[53+i] = alphaU[(i+theShift)];
        }
        String b = new String(theCharArray);
        String reverse="";
        for (int j=0; j<b.length(); j++) {
            char ch = b.charAt(j);
            reverse = ch + reverse;
        }
        
        reverse = reverse.trim();
        b = b.trim();

        return b;
            
    }

    /**
     * The overriden method of encrypt which loops to encrypt each character one by one
     */
    public String encrypt(String msg) {
        char[] charArray = new char[msg.length()];
        
        for (int i=0; i<msg.length(); i++) {
                
            char theChar = msg.charAt(i);
            if (Character.isUpperCase(theChar) == (true)) {
                theChar = Character.toLowerCase(theChar);
                char outc = encrypt(theChar);
                outc = Character.toUpperCase(outc);
                charArray[i] = outc;
            }
            else {
                char outc = encrypt(theChar);
                charArray[i] = outc;
            }
        }

        String b = new String(charArray);
        System.out.println(b);
        return b; 
        
    }

    /**
     * The overriden method of decrypt which loops to decrypt each character one by one
     */
    public String decrypt(String msg) {
        char[] charArray = new char[msg.length()];

        for (int i=0; i<msg.length(); i++) {
                
            char theChar = msg.charAt(i);
            if (Character.isUpperCase(theChar) == (true)) {
                theChar = Character.toLowerCase(theChar);
                char outc = decrypt(theChar);
                outc = Character.toUpperCase(outc);
                charArray[i] = outc;
            }
            else {
                char outc = decrypt(theChar);
                charArray[i] = outc;
            }
        }

        String b = new String(charArray);
        System.out.println(b);
        return b; 
    }

    
    

    private int shift;

    /**
     * The main method which encrypts a string with the Caesar cipher
     * @param args
     */
    public static void main(String args[]) {
        if (args.length > 3) {
            System.out.println("Too many parameters!");
            System.out.println("Usage: java Caesar encrypt n \"cipher text\"");
        }
        else if (args.length < 3) {
            System.out.println("Too few parameters!");
            System.out.println("Usage: java Caesar encrypt n \"cipher text\"");
        }
        else if (args.length == 3 && (args[0].equals("decrypt") || args[0].equals("encrypt"))) {
            int num = Integer.parseInt(args[1]);
            
            if (args[0].equals("encrypt")) {
                Cipher c = new Caesar(num);
                c.encrypt(args[2]);
            }

            if (args[0].equals("decrypt")) {
                Cipher c = new Caesar(num);
                c.decrypt(args[2]);
            }
        
        }
        else {
            System.out.println("The first parameter must be \"encrypt\" or \"decrypt\"!");
            System.out.println("Usage: java Caesar encrypt key \"cipher text\"");
        }
    }

    /**
     * A separate main method used within the Vigenere class as it can return a method, unlike the normal main method in this class
     * @param args
     * @return an encrypted string
     */
    public static String main1(String args[]) {
        if (args.length > 3) {
            System.out.println("Too many parameters!");
            System.out.println("Usage: java Caesar encrypt n \"cipher text\"");
            return "0";
        }
        else if (args.length < 3) {
            System.out.println("Too few parameters!");
            System.out.println("Usage: java Caesar encrypt n \"cipher text\"");
            return "0";
        }
        else if (args.length == 3 && (args[0].equals("decrypt") || args[0].equals("encrypt"))) {
            theString = args[0];
            int num = Integer.parseInt(args[1]);
            Caesar n = new Caesar(num);
            String c = new String(theNormalCharArray);
            Caesar n1 = new Caesar(c);

            char[] charArray = new char[args[2].length()];
            
            for (int i=0; i<args[2].length(); i++) {
                
                char theChar = args[2].charAt(i);
                if (Character.isUpperCase(theChar) == (true)) {
                    theChar = Character.toLowerCase(theChar);
                    if (args[0].equals("encrypt")) {
                        char outc = n1.encrypt(theChar);
                        outc = Character.toUpperCase(outc);
                        charArray[i] = outc;

                        //System.out.println(args[2].charAt(i));
                        //System.out.println(outc);
                    }
                    else {
                        char outc = n1.decrypt(theChar);
                        outc = Character.toUpperCase(outc);
                        charArray[i] = outc;
                    }
                }
                else {
                    if (args[0].equals("encrypt")) {
                        char outc = n1.encrypt(theChar);
                        charArray[i] = outc;

                        //System.out.println(args[2].charAt(i));
                        //System.out.println(outc);
                    }
                    else {
                        char outc = n1.decrypt(theChar);
                        charArray[i] = outc;
                    }
                }
            }
            String b = new String(charArray);
            return b;            
        }
        else {
            System.out.println("The first parameter must be \"encrypt\" or \"decrypt\"!");
            System.out.println("Usage: java MonoAlphaSubstitution encrypt key \"cipher text\"");
            return "0";
        }
    }
}
