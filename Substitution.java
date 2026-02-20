/**
 * An abstract class that allows for simple substiution to enable ciphers
 * It inherits from cipher
 */
public abstract class Substitution implements Cipher {
    // The overriden methods within substitution that override the methods from cipher
    public abstract char encrypt(char c);
    public abstract char decrypt(char c);

    /**
     * This method takes a method from Cipher and implements it with it's own overridden methods inside to loop 
     * and overall encrypt a complete string by doing an encryption cipher in turn by each character
     * @param plaintext
     * @return the encoded text
     */
    public String encrypt(String plaintext) {
        char[] a = new char[plaintext.length()];

        for (int i=0; i<plaintext.length(); i++) {
            char ch1 = plaintext.charAt(i);
            char ch2 = encrypt(ch1);
            a[i] = ch2;
        }
        String b = new String(a);
        return b;
    }
    /**
     * This method takes a method from Cipher and implements it with it's own overridden methods inside to loop 
     * and overall decrypt a complete string by doing a decryption cipher in turn by each character
     * @param plaintext
     * @return the encoded text
     */
    public String decrypt(String cryptotext) {
        char[] a = new char[cryptotext.length()];

        for (int i=0; i<cryptotext.length(); i++) {
            char ch1 = cryptotext.charAt(i);
            char ch2 = decrypt(ch1);
            a[i] = ch2;
        }
        String b = new String(a);
        return b;
    }
}