
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class View extends JPanel {
    private JButton[] numButtons;
    private JButton[] funcButtons;
    private JButton posneg;
    private final JLabel outputLabel;
    private final JButton clearButton;
    private final Font font;

    public View() {
        super(new BorderLayout());
        font = new Font("Arial", Font.PLAIN, 24);
        // Create the text dispay
        outputLabel = createOutputLabel();
        clearButton = new JButton("C");
        clearButton.setFont(new Font("Arial", Font.ITALIC, 20));
        JPanel topRow = new JPanel(new BorderLayout(0, 0));

        topRow.add(outputLabel, BorderLayout.CENTER);
        topRow.add(clearButton, BorderLayout.EAST);

        this.add(topRow, BorderLayout.NORTH);
        // Create the number and function pads
        JPanel pad = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        pad.add(createNumberPad());
        pad.add(createFunctionPad());
        this.add(pad, BorderLayout.CENTER);
    }

    private JLabel createOutputLabel() {
        JLabel lbl = new JLabel("0", JLabel.RIGHT);
        lbl.setFont(font);
        lbl.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        lbl.setAlignmentX(RIGHT_ALIGNMENT);
        return lbl;
    }

    private JPanel createNumberPad() {
        JPanel numberPad = new JPanel(new GridLayout(5, 3));
        numButtons = new JButton[11];
        for (int i = 9; i > 0; i--) {
            numButtons[i] = new JButton(String.valueOf(i));
            numButtons[i].setFont(font);
            numberPad.add(numButtons[i]);
        }
        posneg = new JButton("+/-");
        numberPad.add(posneg);
        numButtons[0] = new JButton("0");
        numButtons[0].setFont(font);
        numberPad.add(numButtons[0]);

        numButtons[10] = new JButton(".");
        numButtons[10].setFont(font);
        numberPad.add(numButtons[10]);
        return numberPad;
    }

    private JPanel createFunctionPad() {
        JPanel functionPad = new JPanel(new GridLayout(5, 1));
        funcButtons = new JButton[5];
        funcButtons[0] = new JButton("+");
        funcButtons[0].setFont(font);
        functionPad.add(funcButtons[0]);
        funcButtons[1] = new JButton("-");
        funcButtons[1].setFont(font);
        functionPad.add(funcButtons[1]);
        funcButtons[2] = new JButton("*");
        funcButtons[2].setFont(font);
        functionPad.add(funcButtons[2]);
        funcButtons[3] = new JButton("/");
        funcButtons[3].setFont(font);
        functionPad.add(funcButtons[3]);
        funcButtons[4] = new JButton("=");
        funcButtons[4].setFont(font);
        functionPad.add(funcButtons[4]);
        return functionPad;
    }

    // register listeners
    public void addNumberButtonListener(ActionListener listener) {
        
    }

    public void addFunctionButtonListener(ActionListener listener) {
        
    }

    public void setOutputText(String text) {
        
    }

    public void posnegListener(ActionListener listener) {
        
    }

    public void clearListener(ActionListener listener) {
       
    }
}
