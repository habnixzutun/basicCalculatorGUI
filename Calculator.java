package Calculator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.awt.event.ActionEvent;

public class Calculator extends JFrame {
    JLabel label;
    Container container;
    CalcLabel calcLabel;
    Container buttonContainer;
    NumberButton[] numberButtons = new NumberButton[10];
    ActionButton addButton, subButton, mulButton, divButton, eqButton, delButton;
    ArrayList<Object> processStack = new ArrayList<Object>();
    
    public Calculator() {
        setTitle("Calculator");
        setSize(400, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        container = getContentPane();
        buttonContainer = new Container();

        container.setLayout(new BorderLayout());
        container.setBackground(Color.DARK_GRAY);
        buttonContainer.setLayout(new GridLayout(4, 4, 5, 5));
       
        calcLabel = new CalcLabel(container.getWidth());

        container.add(calcLabel, BorderLayout.NORTH);
        container.add(buttonContainer, BorderLayout.CENTER);

        instantiateButtons();
        addButtonsToContainer();
    }

    public void instantiateButtons() {
        NumberButton tmp_button;
        for (int i = 0; i < numberButtons.length; i++) {
            tmp_button = new NumberButton(i);
            tmp_button.addActionListener(new NumberButtonListener());
            numberButtons[i] = tmp_button;
        }
        addButton = (new ActionButton("+"));
        subButton = new ActionButton("-");
        mulButton = new ActionButton("*");
        divButton = new ActionButton("/");
        eqButton = new ActionButton("=");
        delButton = new ActionButton("DEL");

        addButton.addActionListener(new ActionButtonListener());
        subButton.addActionListener(new ActionButtonListener());
        mulButton.addActionListener(new ActionButtonListener());
        divButton.addActionListener(new ActionButtonListener());
        eqButton.addActionListener(new EqualsButtonListener());
        delButton.addActionListener(new DelButtonListener());
        
    }

    public void addButtonsToContainer() {
        for (int i = numberButtons.length - 1; i >= 0; i--) {
            buttonContainer.add(numberButtons[i]);
        }
        buttonContainer.add(addButton);
        buttonContainer.add(subButton);
        buttonContainer.add(mulButton);
        buttonContainer.add(divButton);
        buttonContainer.add(delButton);
        buttonContainer.add(eqButton);
    }

    public class NumberButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            NumberButton button = (NumberButton) e.getSource();
            if (processStack.size() > 0 && processStack.get(processStack.size() - 1) instanceof Integer) {
                processStack.set(processStack.size() - 1, (Integer) processStack.get(processStack.size() - 1) * 10 + button.value);
            } else {
                processStack.add(button.value);
            }
            calcLabel.setText(calcLabel.getText() + button.value);
            // System.out.println(calcLabel.getText());
        }
    }

    public class ActionButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (processStack.size() == 0) {
                return;
            }
            if (processStack.get(processStack.size() - 1) instanceof String) {
                processStack.set(processStack.size() - 1, ((ActionButton) e.getSource()).getText());
                String currentText = calcLabel.getText();
                calcLabel.setText(currentText.substring(0, currentText.length() - 1) + ((ActionButton) e.getSource()).getText());
                return;
            }
            ActionButton button = (ActionButton) e.getSource();
            processStack.add(button.getText());
            calcLabel.setText(calcLabel.getText() + button.getText());
            System.out.println(processStack);
        }
    }

    public class DelButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (processStack.size() > 0 && processStack.get(processStack.size() - 1) instanceof String) {
                System.out.println("Removing operator" + processStack);
                processStack.remove(processStack.size() - 1);
            }
            else if (processStack.size() > 0 && processStack.get(processStack.size() - 1) instanceof Integer) {
                int lastNum = (Integer) processStack.get(processStack.size() - 1);
                if (lastNum < 10) {
                    processStack.remove(processStack.size() - 1);
                } else {
                    processStack.set(processStack.size() - 1, lastNum / 10);
                }
                System.out.println("Removing number" + processStack);
            }
            String currentText = calcLabel.getText();
            if (currentText.length() > 0) {
                calcLabel.setText(currentText.substring(0, currentText.length() - 1));
            }

            System.out.println(processStack);
        }
    }

    public class EqualsButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            ArrayList<Object> cProcessStack = copyProcessStack();
            if (cProcessStack.size() == 0) {
                return;
            }
            if (cProcessStack.get(cProcessStack.size() - 1) instanceof String) {
                cProcessStack.remove(cProcessStack.size() - 1);
            }

            for (int i = 0; i < cProcessStack.size(); i++) {
                Object o = cProcessStack.get(i);
                if (o instanceof String) {
                    int tmp;
                    String operator = (String) o;
                    switch (operator) {
                        case "*":
                            tmp = (Integer) cProcessStack.get(i - 1) * (Integer) cProcessStack.get(i + 1);
                            cProcessStack.set(i - 1, tmp);
                            cProcessStack.remove(i);
                            cProcessStack.remove(i);
                            i--;
                            break;
                        case "/":
                            try {
                                tmp = (Integer) cProcessStack.get(i - 1) / (Integer) cProcessStack.get(i + 1);
                            } catch (ArithmeticException ex) {
                                JOptionPane.showMessageDialog(null, "Cannot divide by zero", "Error", JOptionPane.ERROR_MESSAGE);
                                return;
                            }
                            cProcessStack.set(i - 1, tmp);
                            cProcessStack.remove(i);
                            cProcessStack.remove(i);
                            i--;
                            break;
                        default:
                            break;
                    }
                }
                System.out.println(cProcessStack);
            }
            
            for (int i = 0; i < cProcessStack.size(); i++) {
                Object o = cProcessStack.get(i);
                if (o instanceof String) {
                    int tmp;
                    String operator = (String) o;
                    switch (operator) {
                        case "+":
                            tmp = (Integer) cProcessStack.get(i - 1) + (Integer) cProcessStack.get(i + 1);
                            cProcessStack.set(i - 1, tmp);
                            cProcessStack.remove(i);
                            cProcessStack.remove(i);
                            i--;
                            break;
                        case "-":
                            tmp = (Integer) cProcessStack.get(i - 1) - (Integer) cProcessStack.get(i + 1);
                            cProcessStack.set(i - 1, tmp);
                            cProcessStack.remove(i);
                            cProcessStack.remove(i);
                            i--;
                            break;
                        default:
                            break;
                    }
                }
                System.out.println(cProcessStack);
            }
            for (Object o : cProcessStack) {
                if (o instanceof Integer) {
                    int num = (Integer) o;
                    if (num < 0) {
                        processStack.clear();
                        calcLabel.setText("");
                        JOptionPane.showMessageDialog(null, "You hit an Integer Overflow", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        }
    }

    public ArrayList<Object> copyProcessStack() {
        ArrayList<Object> copy = new ArrayList<Object>();
        for (Object o : processStack) {
            copy.add(o);
        }
        return copy;
    }

    public static void main(String[] args) {
        Calculator frame = new Calculator();
        frame.setVisible(true);
    }
}

