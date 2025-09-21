import java.awt.*;
import java.awt.event.*;

public class tamil_name extends Frame {
    // Name to display in Tamil (replace with your own name in your language if different)
    private final String name = "கார்த்திக்"; // "Karthik" in Tamil

    // Array of Tamil characters for demonstration (use other characters for other languages)
    private final char[] tamilCharacters = {
        'அ', 'ஆ', 'இ', 'ஈ', 'உ', 'ஊ', 'எ', 'ஏ', 'ஐ', 'ஒ', 'ஓ', 'ஔ'
    };

    // Constructor to set up the AWT frame
    public tamil_name() {
        setTitle("Display Name in Regional Language");
        setSize(400, 200);
        setLayout(null);

        // Set up a window close event
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });
    }

    // Override the paint method to draw the name in Tamil on the frame
    @Override
    public void paint(Graphics g) {
        g.setFont(new Font("Arial Unicode MS", Font.PLAIN, 24)); // Use a Unicode font that supports Tamil
        g.drawString("Name in Tamil: " + name, 50, 100); // Display name in Tamil

        System.out.println("Tamil Characters and their Unicode values:");
        for (char ch : tamilCharacters) {
            System.out.printf("Character: %c, Unicode: \\u%04x%n", ch, (int) ch);
        }
    }

    // Main method to launch the AWT frame
    public static void main(String[] args) {
        RegionalLanguageDisplay frame = new RegionalLanguageDisplay();
        frame.setVisible(true);
    }
}
