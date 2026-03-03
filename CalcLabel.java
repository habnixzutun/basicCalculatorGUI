package Calculator;

import javax.swing.*;
import java.awt.*;

public class CalcLabel extends JLabel {
    public CalcLabel(int containerWidth) {
        this.setPreferredSize(new Dimension(containerWidth, 150));
        this.setBackground(Color.GRAY);
        this.setOpaque(true);
        this.setFocusable(false);
        this.setFont(new Font("Arial", Font.BOLD, 24));
    }
}
