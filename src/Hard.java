import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Hard implements ActionListener {
    private JFrame mainFrame;
    private JLabel statusLabel;
    private JLabel label_1;
    private JLabel label_2;
    private JLabel label_3;
    private JLabel label_4;
    private JLabel label_5;
    private JLabel label_6;
    private JLabel label_7;
    private JLabel label_8;
    private JLabel label_9;
    private JLabel label_10;
    private JLabel label_11;
    private JPanel controlPanel;
    private JPanel rightPanel;
    private JPanel leftPanel;
    private JPanel lowestPanel;
    private JPanel upperPanel;
    private JPanel lowerPanel;

    private JMenuBar mb;
    private JMenu file, edit, help;
    private JMenuItem cut, copy, paste, selectAll;
    private JTextArea ta; //typing area
    private int WIDTH = 800;
    private int HEIGHT = 700;


    public Hard() {
        prepareGUI();
    }

    public static void main(String[] args) {
       Hard hard = new Hard();
       hard.showEventDemo();
    }

    private void prepareGUI() {
        mainFrame = new JFrame("Java SWING Examples");
        mainFrame.setSize(WIDTH, HEIGHT);
        mainFrame.setLayout(new GridLayout(2, 1));
        //GridLayout makes everything the same size
        //todo: definition of borderlayout.

        //menu at top
        cut = new JMenuItem("cut");
        copy = new JMenuItem("copy");
        paste = new JMenuItem("paste");
        selectAll = new JMenuItem("selectAll");
        cut.addActionListener(this);
        copy.addActionListener(this);
        paste.addActionListener(this);
        selectAll.addActionListener(this);

        mb = new JMenuBar();
        file = new JMenu("File");
        edit = new JMenu("Edit");
        help = new JMenu("Help");
        edit.add(cut);
        edit.add(copy);
        edit.add(paste);
        edit.add(selectAll);
        mb.add(file);
        mb.add(edit);
        mb.add(help);
        //end menu at top

//        ta = new JTextArea();
//        ta.setBounds(50, 5, WIDTH-100, HEIGHT-50);
//        mainFrame.add(ta);//add typing area, the top layer
        mainFrame.setJMenuBar(mb); //set menu bar

        mainFrame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent windowEvent) {
                System.exit(0);
            }
        });
        controlPanel = new JPanel();
        mainFrame.setVisible(true);//needs to be added for the changes to be seen.
    }

    private void showEventDemo() {

        JButton okButton = new JButton("OK");
        JButton submitButton = new JButton("Submit");
        JButton cancelButton = new JButton("Cancel");
        JButton deleteButton = new JButton("Delete");
        JButton enterButton = new JButton("Enter");
        JButton shiftButton = new JButton("Shift");
        JButton escapeButton = new JButton("Escape");
        JButton findButton = new JButton("Find");
        JButton speakButton = new JButton("Speak");
        JButton optionButton = new JButton("Option");

        statusLabel = new JLabel(" ");
        statusLabel.setSize(350, 100);
        label_1 = new JLabel("Label 1");
        label_1.setSize(350, 100);
        label_2 = new JLabel("Label 2");
        label_2.setSize(350, 100);
        label_3 = new JLabel("Label 3");
        label_3.setSize(350, 100);
        label_4 = new JLabel("Label 4");
        label_4.setSize(350, 100);
        label_5 = new JLabel("Label 5");
        label_5.setSize(350, 100);
        label_6 = new JLabel("Label 6");
        label_6.setSize(350, 100);
        label_7 = new JLabel("Label 3");
        label_7.setSize(350, 100);
        label_8 = new JLabel("Label 4");
        label_8.setSize(350, 100);
        label_9 = new JLabel("Label 5");
        label_9.setSize(350, 100);
        label_10 = new JLabel("Label 6");
        label_10.setSize(350, 100);
        label_11 = new JLabel("Label 6");
        label_11.setSize(350, 100);



        //making top right panel
        JPanel rightPanel= new JPanel();
        rightPanel.setLayout(new GridLayout(3,3));

        rightPanel.add(label_1);
        rightPanel.add(okButton);
        rightPanel.add(label_2);
        rightPanel.add(submitButton);
        rightPanel.add(label_3);
        rightPanel.add(speakButton);
        rightPanel.add(label_4);
        rightPanel.add(optionButton);
        rightPanel.add(label_5);

        //making top left panel
        JPanel leftPanel= new JPanel();
        leftPanel.setLayout(new GridLayout(2,1));
        leftPanel.add(statusLabel);
        leftPanel.add(cancelButton);

        //making the top panel
        JPanel upperPanel= new JPanel();
        upperPanel.setLayout(new BorderLayout());
        upperPanel.add(rightPanel, BorderLayout.WEST);
        upperPanel.add(leftPanel, BorderLayout.EAST);


        //making the most bottom panel
        JPanel lowestPanel = new JPanel();
        lowestPanel.setLayout(new GridLayout(1,9));
        lowestPanel.add(label_6);
        lowestPanel.add(enterButton);
        lowestPanel.add(label_7);
        lowestPanel.add(shiftButton);
        lowestPanel.add(label_8);
        lowestPanel.add(escapeButton);
        lowestPanel.add(label_9);
        lowestPanel.add(findButton);
        lowestPanel.add(label_10);

        //making the bottom panel
        JPanel lowerPanel = new JPanel();
        lowerPanel.setLayout(new BorderLayout());
        lowerPanel.add(lowestPanel, BorderLayout.SOUTH);



        //what they are trying to scream
        okButton.setActionCommand("OK");
        submitButton.setActionCommand("Submit");
        cancelButton.setActionCommand("Cancel");
        deleteButton.setActionCommand("Delete");
        enterButton.setActionCommand("Enter");
        shiftButton.setActionCommand("Shift");
        escapeButton.setActionCommand("Escape");
        findButton.setActionCommand("Find");
        speakButton.setActionCommand("Speak");
        optionButton.setActionCommand("Option");

        //add them to mainframe
        mainFrame.add(upperPanel);
        mainFrame.add(lowerPanel);


        //who listens for these screams
        okButton.addActionListener(new ButtonClickListener());
        submitButton.addActionListener(new ButtonClickListener());
        cancelButton.addActionListener(new ButtonClickListener());
        deleteButton.addActionListener(new ButtonClickListener());
        enterButton.addActionListener(new ButtonClickListener());
        shiftButton.addActionListener(new ButtonClickListener());
        escapeButton.addActionListener(new ButtonClickListener());
        findButton.addActionListener(new ButtonClickListener());
        speakButton.addActionListener(new ButtonClickListener());
        optionButton.addActionListener(new ButtonClickListener());


        mainFrame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == cut)
            ta.cut();
        if (e.getSource() == paste)
            ta.paste();
        if (e.getSource() == copy)
            ta.copy();
        if (e.getSource() == selectAll)
            ta.selectAll();
    }

    private class ButtonClickListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand();
            System.out.println(command);

            if (command.equals("OK")) {
                statusLabel.setText("Ok Button clicked.");
            } else if (command.equals("Submit")) {
                statusLabel.setText("Submit Button clicked.");
            } else if (command.equals("Cancel")) {
                statusLabel.setText("Cancel Button clicked.");
            } else if (command.equals("Delete")) {
                statusLabel.setText("Delete Button clicked.");
            } else if (command.equals("Enter")) {
                statusLabel.setText("Enter Button clicked.");
            } else if (command.equals("Shift")) {
                statusLabel.setText("Shift Button clicked.");
            } else if (command.equals("Escape")) {
                statusLabel.setText("Escape Button clicked.");
            } else if (command.equals("Find")) {
                statusLabel.setText("Find Button clicked.");
            } else if (command.equals("Speak")) {
                statusLabel.setText("Speak Button clicked.");
            } else if (command.equals("Option")) {
                statusLabel.setText("Option Button clicked.");
            }
        }
    }
}

