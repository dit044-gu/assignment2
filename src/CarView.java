import javax.swing.*;
import java.awt.*;

/**
 * View: the window with the buttons. It knows the commands it may call
 * (CarCommands) and the panel it shows, but no controller, no model and no car classes.
 */
public class CarView extends JFrame {
    public static final int X = 800;
    public static final int Y = 800;

    private final CarCommands commands;
    private final DrawPanel drawPanel;

    private final JPanel controlPanel = new JPanel();

    private final JPanel gasPanel = new JPanel();
    private JSpinner gasSpinner;

    private int gasAmount = 50;
    private final JLabel gasLabel = new JLabel("Amount of gas");

    private final JButton gasButton = new JButton("Gas");
    private final JButton brakeButton = new JButton("Brake");
    private final JButton leftButton = new JButton("← Turn left ←");
    private final JButton rightButton = new JButton("→ Turn right →");
    private final JButton turboOnButton = new JButton("Saab Turbo on");
    private final JButton turboOffButton = new JButton("Saab Turbo off");

    private final JButton startButton = new JButton("Start all cars");
    private final JButton stopButton = new JButton("Stop all cars");

    // Constructor
    public CarView(String framename, CarCommands commands, DrawPanel drawPanel) {
        this.commands = commands;
        this.drawPanel = drawPanel;
        initComponents(framename);
    }

    // Sets everything in place and fits everything
    // TODO: Take a good look and make sure you understand (roughly) how these methods and components work
    private void initComponents(String title) {
        this.setTitle(title);
        this.setPreferredSize(new Dimension(X,Y));
        this.setLayout(new FlowLayout(FlowLayout.LEFT, 0, 0));

        this.add(drawPanel);

        SpinnerModel spinnerModel =
                new SpinnerNumberModel(gasAmount, //initial value
                        0, //min
                        100, //max
                        1);//step
        gasSpinner = new JSpinner(spinnerModel);
        gasSpinner.addChangeListener(e -> {
                gasAmount = (int) ((JSpinner)e.getSource()).getValue();
        });

        gasPanel.setLayout(new BorderLayout());
        gasPanel.add(gasLabel, BorderLayout.PAGE_START);
        gasPanel.add(gasSpinner, BorderLayout.PAGE_END);

        this.add(gasPanel);

        controlPanel.setLayout(new GridLayout(4,2));

        controlPanel.add(gasButton);
        controlPanel.add(turboOnButton);
        controlPanel.add(brakeButton);
        controlPanel.add(turboOffButton);
        controlPanel.add(leftButton);
        controlPanel.add(rightButton);
        controlPanel.setPreferredSize(new Dimension((X/2)+4, 200));
        this.add(controlPanel);
        controlPanel.setBackground(Color.CYAN);


        startButton.setBackground(Color.blue);
        startButton.setForeground(Color.green);
        startButton.setPreferredSize(new Dimension(X/5-15,200));
        this.add(startButton);


        stopButton.setBackground(Color.red);
        stopButton.setForeground(Color.black);
        stopButton.setPreferredSize(new Dimension(X/5-15,200));
        this.add(stopButton);

        // The listeners only forward the user's request
        gasButton.addActionListener(e -> {
            commands.gas(gasAmount);
        });
        brakeButton.addActionListener(e -> {
            commands.brake(gasAmount);
        });
        startButton.addActionListener(e -> {
            commands.startAll();
        });
        stopButton.addActionListener(e -> {
            commands.stopAll();
        });
        leftButton.addActionListener(e -> {
            commands.turnLeft();
        });
        rightButton.addActionListener(e -> {
            commands.turnRight();
        });
        turboOnButton.addActionListener(e -> {
            commands.turboOn();
        });
        turboOffButton.addActionListener(e -> {
            commands.turboOff();
        });

        // Make the panel layout more compact
        this.pack();

        // Get the screen resolution
        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
        // Center the frame
        this.setLocation(dim.width/2-this.getSize().width/2, dim.height/2-this.getSize().height/2);
        // Make the frame visible
        this.setVisible(true);
        // Make sure the frame exits when "x" is pressed
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}