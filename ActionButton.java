package Calculator;

import javax.swing.*;
import java.awt.*;

public class ActionButton extends JButton {
    public ActionButton(String text) {
        if (!text.equals("+") && !text.equals("-") && !text.equals("*") && !text.equals("/") && !text.equals("=") && !text.equals("DEL")) {
            throw new IllegalArgumentException("Invalid action button text: " + text);
        }
        super(text);
        setFont(new Font("Arial", Font.BOLD, 20));
        setBackground(Color.LIGHT_GRAY);
        setFocusPainted(false);
    }
    
}
