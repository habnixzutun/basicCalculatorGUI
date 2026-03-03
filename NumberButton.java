package Calculator;

import javax.swing.*;
import java.awt.*;

public class NumberButton extends JButton {
    int value;
    public NumberButton(int value) {
        super(value + "");
        this.value = value;
        setFont(new Font("Arial", Font.BOLD, 20));
        setBackground(Color.LIGHT_GRAY);
        setFocusPainted(false);
    }
    
}