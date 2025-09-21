public class TamilName {
    public static void main(String[] args) {
        // Unicode values for the Tamil letters in "Karthik"
        char[] tamilName = {
            '\u0b95', // க (Ka)
            '\u0bbe', // ா (Aa)
            '\u0bb0', // ர (Ra)
            '\u0bcd', // ் (Virama)
            '\u0ba4', // த (Ta)
            '\u0bbf', // ி (I)
            '\u0b95'  // க (Ka)
        };
        
        // Concatenating the characters to form the name
        String nameInTamil = new String(tamilName);

        // Printing the name in Tamil
        System.out.println("Name in Tamil: " + nameInTamil);
    }
}
