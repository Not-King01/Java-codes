import java.awt.*;
import java.io.File;
import java.io.FileInputStream;

public class RegionalLanguageDisplay {
    public static void main(String[] args) {
        // Create Frame
        Frame frame = new Frame("Tamil Display");
        frame.setSize(400, 200);
        frame.setLayout(new FlowLayout());

        String tamilName = "\u0B95\u0BBE\u0BB0\u0BCD\u0BA4\u0BCD\u0BA4\u0BBF\u0B95\u0BCD"; 

        try {
         
            File fontFile = new File("latha.ttf");
            if (!fontFile.exists()) {
                System.out.println("Font file not found: " + fontFile.getAbsolutePath());
                return;
            }

            Font tamilFont = Font.createFont(Font.TRUETYPE_FONT, new FileInputStream(fontFile));
            tamilFont = tamilFont.deriveFont(Font.PLAIN, 20);

            Label nameLabel = new Label(tamilName);
            nameLabel.setFont(tamilFont); 
            frame.add(nameLabel);

            System.out.println("Font loaded successfully: " + tamilFont.getFontName());
        } catch (Exception e) {
            System.out.println("Error loading font: " + e.getMessage());
            return;
        }

        System.out.println("Tamil Name (Unicode Values):");
        for (char c : tamilName.toCharArray()) {
            System.out.println("Character: " + c + " Unicode: " + String.format("\\u%04X", (int) c));
        }

        frame.setVisible(true);

        frame.addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                System.exit(0);
            }
        });
    }}
