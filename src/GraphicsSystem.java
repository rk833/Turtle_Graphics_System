// Importing classes for handling events
import java.awt.event.*;  
import javax.swing.*;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.imageio.ImageIO;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import uk.ac.leedsbeckett.oop.OOPGraphics;

	//Extending OOPGraphics which allows to use turtle graphics methods
	public class GraphicsSystem extends OOPGraphics implements ActionListener {

    private static final long serialVersionUID = 1L;  // Serial version UID for serialization compatibility.
    private Integer angle;
    // List to store the commands entered by the user
    private List<String> commands = new ArrayList<String>();
    private boolean saveImage = false;
    private boolean saveCommand = false;
    private boolean changesMade = true;
    // Declares a JMenuItem named menuItemAbout.
    private final JMenuItem menuItemAbout;
    
    // Constructor method for GraphicsSystem class.
    public GraphicsSystem() {
        JFrame mainFrame = new JFrame();  // Creates a new JFrame object for the main window.
        mainFrame.setTitle("Turtle Graphics App");
        mainFrame.setLayout(new FlowLayout());   
        
        // Creating menu items
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenu helpMenu = new JMenu("Help");
        // Creating file menu items
        JMenuItem saveImageMenuItem = new JMenuItem("Save Image");
        JMenuItem loadImageMenuItem = new JMenuItem("Load Image");
        JMenuItem saveCommandMenuItem = new JMenuItem("Save Command");
        JMenuItem loadCommandMenuItem = new JMenuItem("Load Command");
        JMenuItem exitMenuItem = new JMenuItem("Exit");
        // Creating help menu item
        menuItemAbout = new JMenuItem("About");
        // Adding action listeners to menu items
        saveImageMenuItem.addActionListener(this);
        loadImageMenuItem.addActionListener(this);
        saveCommandMenuItem.addActionListener(this);
        loadCommandMenuItem.addActionListener(this);
        exitMenuItem.addActionListener(this);
        menuItemAbout.addActionListener(this);
        // Adding file menu items to file menu
        fileMenu.add(saveImageMenuItem);
        fileMenu.add(loadImageMenuItem);
        fileMenu.add(saveCommandMenuItem);
        fileMenu.add(loadCommandMenuItem);
        fileMenu.add(exitMenuItem);
        // Setting mnemonic keys for quick keyboard access
        fileMenu.setMnemonic(KeyEvent.VK_F);
        helpMenu.setMnemonic(KeyEvent.VK_H);
        menuItemAbout.setMnemonic(KeyEvent.VK_A);
        saveImageMenuItem.setMnemonic(KeyEvent.VK_S);
        loadImageMenuItem.setMnemonic(KeyEvent.VK_I);
        saveCommandMenuItem.setMnemonic(KeyEvent.VK_C);
        loadCommandMenuItem.setMnemonic(KeyEvent.VK_L);
        exitMenuItem.setMnemonic(KeyEvent.VK_E);
        // Adding about menu item to help menu
        helpMenu.add(menuItemAbout);
        // Adding menus to menu bar
        menuBar.add(fileMenu);
        menuBar.add(helpMenu);
        // Adding menu bar to main frame
        mainFrame.setJMenuBar(menuBar);
        
        // Sets up the frame
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        short x = (short) ((screenSize.width - 825) / 2);
        short y = (short) ((screenSize.height - 775) / 2);
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.getContentPane().add(this);
        mainFrame.pack();
        mainFrame.setLocation(x, y);
        mainFrame.setVisible(true);
        // Adding turtle graphics panel to main frame
        mainFrame.add(this);

        // Setting up turtle graphics environment
        penDown();
        setStroke(2);
    }
    
    //Method to clear the display
    public void clear() {
 
        // Check if there are any commands drawn on the canvas
        if (changesMade && !saveImage && !commands.isEmpty()) {
            // Check if the current image is saved
            if (!saveImage || !saveCommand) {
                int choice = JOptionPane.showConfirmDialog(null, "Current image is not saved. Do you want to clear?", "Warning", JOptionPane.YES_NO_OPTION);
                if (choice == JOptionPane.NO_OPTION || choice == JOptionPane.CLOSED_OPTION) {
                    return; // If clicked no or closed the dialog box, don't clear the canvas
                }
            }
        }
        
        changesMade = true;

        // Call the super clear method to clear the canvas
        super.clear();

        // Reset the saveImage flag since the canvas is now cleared
        saveImage = false;
    }

    
    // Overrides the actionPerformed method from the ActionListener interface
    @Override
    public void actionPerformed(ActionEvent e) {
        super.actionPerformed(e);  // Calls the actionPerformed method of the superclass (OOPGraphics).
        String actionCommand = e.getActionCommand();
        // Checking which menu item was clicked
        if (actionCommand.equals("Save Image")) {
            saveImage();
            changesMade = true;
        } else if (actionCommand.equals("Load Image")) {
            loadImage();
        } else if (actionCommand.equals("Save Command")) {
            saveCommand();
            changesMade = true;
        } else if (actionCommand.equals("Load Command")) {
            loadCommand();
        } else if (actionCommand.equals("About")) {
        	aboutInfo();
        	JOptionPane.showMessageDialog(null, aboutInfo(), "About", JOptionPane.INFORMATION_MESSAGE);
        } else if (actionCommand.equals("Exit")) {
            exitApplication();
        }
    }
    
    /**
     * Override reset() method to set the reset preferences as required.
     */
    public void reset() {
    	//Calls the reset method of super class.
        super.reset();

        setPenColour(Color.RED);
        penDown();

        displayMessage("OOPGraphics V5.1");
        
        changesMade = true;
    }
    
    
 // Defines a method to display information about the application.
    public String aboutInfo() {
    	// About message
        StringBuilder info = new StringBuilder();
        info.append("Welcome to Turtle Graphics Application!\n\n");
        info.append("This application allows you to create graphics using a turtle graphics system.\n");
        info.append("You can issue commands to control the turtle's movements and draw shapes.\n\n");
        info.append("Available Commands:\n");
        info.append("You can issue commands to control the turtle's movements and draw shapes.\n\n");
        info.append("Available Commands:\n");
        info.append("1. about - Display information about the application and the available commands.\n");
        info.append("2. pattern - Draw a pattern (experimental).\n");
        info.append("3. penup - Lift the pen up so that the turtle's movements do not leave a trace.\n");
        info.append("4. pendown - Put the pen down to start drawing again.\n");
        info.append("5. turnleft <angle> - Turn the turtle left by the specified angle in degrees.\n");
        info.append("6. turnright <angle> - Turn the turtle right by the specified angle in degrees.\n");
        info.append("7. forward <distance> - Move the turtle forward by the specified distance.\n");
        info.append("8. backward <distance> - Move the turtle backward by the specified distance.\n");
        info.append("9. circle <radius> - Draw a circle with the specified radius.\n");
        info.append("10. square <length> - Draw a square with the specified side length.\n");
        info.append("11. equitriangle <size> - Draw an equilateral triangle with the specified side length.\n");
        info.append("12. triangle <side1>,<side2>,<side3> - Draw a triangle with the specified side lengths.\n");
        info.append("13. penwidth <width> - Set the width of the pen for drawing.\n");
        info.append("14. pen <red>,<green>,<blue> - Set the color of the pen using RGB values.\n");
        info.append("15. pen red - Set the pen color to red.\n");
        info.append("16. pen blue - Set the pen color to blue.\n");
        info.append("17. pen yellow - Set the pen color to yellow.\n");
        info.append("18. pen green - Set the pen color to green.\n");
        info.append("19. reset - Reset the graphics system to its initial state.\n");
        info.append("20. clear/cls - Clear the drawing area.\n");
        info.append("21. saveimage - Save the current drawing as an image.\n");
        info.append("22. loadimage - Load a previously saved image.\n");
        info.append("23. savecommand - Save the list of commands issued during the session.\n");
        info.append("24. loadcommand - Load previously saved commands and execute them.\n");
        info.append("25. Exit - Exit the program (Menu Item).\r\n" + "\n\n");
        
        info.append("Enjoy creating graphics with Turtle Graphics!\n");
        
        return info.toString();
    }

    // Defines a method to confirm application exit
    private void exitApplication() {
    	
    	// Shows a confirmation dialog with Yes and No options.
        int confirmed = JOptionPane.showConfirmDialog(null,
                "Are you sure you want to exit the program?", "Exit Program Message Box",
                JOptionPane.YES_NO_OPTION);
        // Checks if the user clicked Yes.
        if (confirmed == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
    
	
 // Defines a method to set the pen color with red, green, and blue values.
    public void pencolour(int red, int green, int blue) {
        Color rgbColour = new Color(red, green, blue);
        setPenColour(rgbColour);
    }

 // Defines a method to save the current drawing as an image file
    public void saveImage() {
    	
    	// Creates a file chooser dialog.
        JFileChooser file = new JFileChooser();  
        file.setFileSelectionMode(JFileChooser.FILES_ONLY);
        file.showSaveDialog(null);  // Shows the save dialog and waits for the user's action.
        
        // Retrieves the selected file
        File output_file = file.getSelectedFile(); 
        
        // Checks if a file is selected.
        if (output_file != null) { 				 
            try {
                ImageIO.write(getBufferedImage(), "jpg", output_file);
                saveImage = true;
                JOptionPane.showMessageDialog(null, "Image saved successfully.");  // Displays a success message.
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null, "Image couldnot be saved.");   // Displays an error message if saving fails.
            }
        }
    }
    
    //Defines a method to load a new image
    public void loadImage() {
        // Resets the drawing canvas.
        reset();
        
        // Check if an image has been saved or not
        if (!saveImage) {
            int choice = JOptionPane.showConfirmDialog(null, "Current image is not saved. Do you want to continue?", "Warning", JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.NO_OPTION || choice == JOptionPane.CLOSED_OPTION) {
                return; // If clicked no or closed the dialog box, don't process further
            }
        }
        
        // If saveImage is true or if the user chooses to continue
        JFileChooser file = new JFileChooser();  
        file.setFileSelectionMode(JFileChooser.FILES_ONLY);   // Sets the file chooser to select files only.
        file.showOpenDialog(null);
        File input_file = file.getSelectedFile();
        if (input_file != null) {
            try {
                BufferedImage buffer = ImageIO.read(input_file); // Reads the selected image file into a BufferedImage
                setBufferedImage(buffer); // Sets the loaded image as the current drawing.
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null, "Image could not be loaded.");   // Displays an error message if loading fail
            }
        } else {
            JOptionPane.showMessageDialog(null, "Image loading canceled.");    // Displays a message indicating that image loading was canceled.
        }
    }


    // Defines a method to save the list of used commands to a text file.
    public void saveCommand() {
    	
        JFileChooser file = new JFileChooser();
        file.setFileSelectionMode(JFileChooser.FILES_ONLY);
        file.showSaveDialog(null);

        File output_file = file.getSelectedFile();
        if (output_file != null) {
            try {
            	// Creates a FileWriter to write to the selected file.
                FileWriter writer = new FileWriter(output_file);
                for (String s : commands) {
                    writer.write(s + "\n");  
                }
                writer.close();
                JOptionPane.showMessageDialog(null, "Command saved successfully.");
                saveCommand = true;
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null, "Command couldnot be saved.");
            }
        }
    }
    
    //Defines a method to load the commands.
    public void loadCommand() {
        reset();
        
        // Check if an image has been saved or not
        if (!saveCommand) {
            int choice = JOptionPane.showConfirmDialog(null, "Current command is not saved. Do you want to continue?", "Warning", JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.NO_OPTION || choice == JOptionPane.CLOSED_OPTION) {
                return; 
            }
        }
        // Proceed to load commands if the user chooses to continue
        JFileChooser file = new JFileChooser();
        file.setFileSelectionMode(JFileChooser.FILES_ONLY);
        int result = file.showOpenDialog(null);
        // Checks if the user selected a file.
        if (result == JFileChooser.APPROVE_OPTION) {
            File input_file = file.getSelectedFile();  // Retrieves the selected file
            
            // Creates a BufferedReader to read from the selected file.
            try (BufferedReader reader = new BufferedReader(new FileReader(input_file))) {
                String line;
                
                StringBuilder loadedCommands = new StringBuilder(); // StringBuilder to accumulate loaded commands

                // Read every line from the file and process the commands from the file
                while ((line = reader.readLine()) != null) {
                    processCommand(line);
                    loadedCommands.append(line).append("\n"); // Append each loaded command to the StringBuilder
                }
               
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null, "Command could not be loaded: " + e.getMessage());
            }
        } else if (result == JFileChooser.CANCEL_OPTION) {
            JOptionPane.showMessageDialog(null, "Load command operation canceled.");
        } else if (result == JFileChooser.ERROR_OPTION) {
            JOptionPane.showMessageDialog(null, "Error occurred while selecting file.");
        }
    }
    
    @Override
    // Override method to process the given command
    public void processCommand(String command) {
        command = command.toLowerCase();
        String[] cmd = command.split(" ");	// Split the command into individual parts based on space

        if (cmd.length == 0) {	// Check if the command is empty
            return; // If empty, ignore and return
        }
     // Flag to track if the instruction is valid
        boolean validInstruction = false;
        
     // Start of try block for error handling
        try {
            while (!validInstruction) {
                switch (cmd[0]) {
                
                	// Case for the "name" command
                    case "name":
                        if (cmd.length > 1) {  // Check if there are additional parameters
                            JOptionPane.showMessageDialog(null, "Invalid command. Cannot take any parameters.");
                        } else {
                            about();
                            commands.add(command);  // Add the command to the list of used commands
                        }
                        validInstruction = true;  // Set the flag to true to indicate a valid instruction
                        
                        break; 
                        
                     // Case for the "about" command
                    case "about":
                        if (cmd.length > 1) {  // Check if there are additional parameters
                            JOptionPane.showMessageDialog(null, "Invalid command. Cannot take any parameters.");
                        } else {
                            superAbout();
                            commands.add(command);  // Add the command to the list of used commands
                        }
                        validInstruction = true;  // Set the flag to true to indicate a valid instruction
                        
                        break; 
                        
                     //case for "pattern" command
                    case "pattern":
                        if (cmd.length > 1) {
                            JOptionPane.showMessageDialog(null, "Invalid command: 'drawpattern' command does not take any parameters.");
                        } else {
                            drawPattern();
                            commands.add(command);
                        }
                        validInstruction = true;
                        break;// Exit the switch statement
                        
                     // Case for the "reset" command
                    case "reset":
                        if (cmd.length > 1) {	// Check if there are additional parameters
                            JOptionPane.showMessageDialog(null, "Invalid command. Cannot take any parameters."); // Display error message for invalid parameters
                        } else {
                            reset();  // Call the "reset" method
                        }
                        commands.add(command);
                        validInstruction = true;
                        break;
                        
                     // Case for the "clear" command  
                    case "clear":
                    case "cls":
                        if (cmd.length > 1) { // Check if there are additional parameters
                            JOptionPane.showMessageDialog(null, "Invalid command! Cannot take any parameters.");
                        } else {
                            clear(); 
                            commands.add(command);
                        }
                        validInstruction = true;
                        break;
                        
                     // Case for the "saveimage" command
                    case "saveimage":
                        if (cmd.length > 1) {
                            JOptionPane.showMessageDialog(null, "Invalid command! Cannot take any parameters.");
                        } else {
                            saveImage();  
                            commands.add(command);
                        }
                        validInstruction = true;
                        break;
                        
                     
                     // Case for the "loadimage" command
                    case "loadimage":
                        if (cmd.length > 1) {
                            JOptionPane.showMessageDialog(null, "Invalid command! Cannot take any parameters.");
                        } else {
                        	loadImage();
                            commands.add(command);
                        }
                        validInstruction = true;
                        break;
                        
                     // Case for the "savecommand" command
                    case "savecommand":
                        if (cmd.length > 1) {	// Check if there are additional parameters
                            JOptionPane.showMessageDialog(null, "Invalid command! Cannot take any parameters.");
                        } else {
                            saveCommand();  
                            commands.add(command);
                        }
                        validInstruction = true;  // Set the flag to true to indicate a valid instruction
                        break; 
                        
                     // Case for the "loadcommand" command
                    case "loadcommand":
                        if (cmd.length > 1) {
                            JOptionPane.showMessageDialog(null, "Invalid command! Cannot take any parameters.");
                        } else {
                            loadCommand();  
                            commands.add(command);
                        }
                        validInstruction = true;
                        break;
                        
                     // Case for the "pendown" command
                    case "pendown":
                        if (cmd.length > 1) { //checks if the command has additional parameters
                            JOptionPane.showMessageDialog(null, "Invalid command: 'pendown' command doesnot take any parameters.");
                        } else {
                            penDown();
                            commands.add(command);
                        }
                        validInstruction = true;
                        break;
                        
                     // Case for the "penup" command
                    case "penup":
                        if (cmd.length > 1) {
                            JOptionPane.showMessageDialog(null, "Invalid command: 'penup' command doesnot take any parameters.");
                        } else {
                            penUp();
                            commands.add(command);
                        }
                        validInstruction = true;
                        break;
                        
                     //case for "pencolor" command
                    case "pen":
                        if (cmd.length == 4) {
                            // If the command has 4 arguments, assume RGB values
                            try {
                                int red = Integer.parseInt(cmd[1]);
                                int green = Integer.parseInt(cmd[2]);
                                int blue = Integer.parseInt(cmd[3]);
                                if (red < 0 || red > 255 || green < 0 || green > 255 || blue < 0 || blue > 255) {
                                    JOptionPane.showMessageDialog(null, "Invalid RGB values!");
                                    return;
                                }
                                
                                pencolour(red, green, blue);
                                validInstruction = true;
                            } catch (NumberFormatException e) {
                                JOptionPane.showMessageDialog(null, "Invalid RGB values!");
                                return;
                            }
                        } else if (cmd.length == 2) {
                            // If the command has 2 arguments, assume named color
                            String color = cmd[1];
                            Color penColor;
                            switch (color.toLowerCase()) {
                                // Case statements for named colors
                                case "red":
                                    penColor = Color.RED;
                                    break;
                                case "orange":
                                    penColor = Color.ORANGE;
                                    break;
                                case "yellow":
                                    penColor = Color.YELLOW;
                                    break;
                                case "green":
                                    penColor = Color.GREEN;
                                    break;
                                case "blue":
                                    penColor = Color.BLUE;
                                    break;
                                case "cyan":
                                    penColor = Color.CYAN;
                                    break;
                                case "pink":
                                    penColor = Color.PINK;
                                    break;
                                case "magenta":
                                    penColor = Color.MAGENTA;
                                    break;
                                case "white":
                                    penColor = Color.WHITE;
                                    break;
                                case "black":
                                    penColor = Color.BLACK;
                                    break;
                                default:
                                    JOptionPane.showMessageDialog(null, "Invalid color!");
                                    return;
                            }
                            setPenColour(penColor); //sets the pencolor to specified color
                            validInstruction = true;
                        } else {
                            JOptionPane.showMessageDialog(null, "Invalid command!");
                            return;
                        }
                        break;
                     
                     // Case for the "turnleft" command
                    case "turnleft":
                    case "left":
                        if (cmd.length == 1) {   // If no angle is provided
                        	
                            turnLeft();		
                            commands.add(command);
                        } else if (cmd.length == 2) {  // checks if there are exactly two parts 
                            angle = Integer.parseInt(cmd[1]);
                            if (angle >= 0 && angle <= 360) { // Check if angle is within sensible range
                                turnLeft(angle);
                                commands.add(command);
                            } else {
                                JOptionPane.showMessageDialog(null, "Invalid angle! Angle must be between 0 and 360 degrees.");
                            }
                        } else {
                            JOptionPane.showMessageDialog(null, "Invalid command! Need 0 or 1 parameter in degree.");
                        }
                        validInstruction = true;
                        break;
                        
                     // Case for the "turnright" command
                    case "turnright":
                    case "right":
                        if (cmd.length == 1) { //checks if there is only one part
                            turnRight();
                            commands.add(command);  // Add the command to the list of used commands
                        } else if (cmd.length == 2) {
                            angle = Integer.parseInt(cmd[1]);
                            if (angle >= 0 && angle <= 360) { 
                                turnRight(angle);
                                commands.add(command);
                            } else {
                                JOptionPane.showMessageDialog(null, "Invalid angle! Angle must be between 0 and 360 degrees.");   // Display error message for invalid angle
                            }
                        } else {
                            JOptionPane.showMessageDialog(null, "Invalid command! Need 0 or 1 parameter in degree.");  // Display error message for incorrect parameter count
                        }
                        validInstruction = true;
                        break;
                        
                     //case for "forward" command
                    case "forward":
                        if (cmd.length == 2) { // checks if the command has exactly two parts
                            int distance = Integer.parseInt(cmd[1]);
                            if (distance < 0) {
                                JOptionPane.showMessageDialog(null, "Invalid distance! Distance cannot be negative.");
                                return;
                            } else if (distance > 1500) {
                                JOptionPane.showMessageDialog(null, "Invalid distance! Maximum allowed distance is 1500.");
                                return;
                            }
                            forward(distance);  // Move forward by the specified distance
                            commands.add(command);
                        } else {
                            JOptionPane.showMessageDialog(null, "Invalid command! Need 1 parameter in distance.");
                        }
                        validInstruction = true;
                        break;

                    // Case for the "backward" command
                    case "backward":
                        if (cmd.length == 2) { 	// checks if the command has exactly two parts
                            int distance = Integer.parseInt(cmd[1]);
                            if (distance < 0) {
                                JOptionPane.showMessageDialog(null, "Invalid distance! Distance cannot be negative.");
                                return;
                            } else if (distance > 1500) {
                                JOptionPane.showMessageDialog(null, "Invalid distance! Maximum allowed distance is 1500.");
                                return;
                            }
                            forward(-distance);  // Move backward by the specified distance
                            commands.add(command);
                        } else {
                            JOptionPane.showMessageDialog(null, "Invalid command! Need 1 parameter in distance.");
                        }
                        validInstruction = true;
                        break;      
                        
                     // Case for the "penwidth" command
                    case "penwidth":
                        if (cmd.length == 2) {  	// checks if the command has exactly two parts
                            int width = Integer.parseInt(cmd[1]);  
                            if (width >= 0) {  // Check if width is non-negative
                                setStroke(width); 
                                commands.add(command);
                            } else {
                                JOptionPane.showMessageDialog(null, "Pen width cannot be negative.");
                            }
                        } else {
                            JOptionPane.showMessageDialog(null, "Invalid command! Need 1 parameter for Thickness.");
                        }
                        validInstruction = true;
                        break;
                        
                     // Case for the "equilateraltriangle" command
                    case "equitriangle":
                        if (cmd.length == 2) {  	// checks if the command has exactly two parts
                            int sideLength = Integer.parseInt(cmd[1]);
                            equiTriangle(sideLength);  // Call the method to draw an equilateral triangle
                            commands.add(command);
                        } else {
                            JOptionPane.showMessageDialog(null, "Invalid command! One parameter as side length is needed");
                        }
                        validInstruction = true;
                        break;

                    // Case for the "triangle" command
                    case "triangle":
                        if (cmd.length == 4) {  // If three parameters are provided
                            int side1 = Integer.parseInt(cmd[1]);
                            int side2 = Integer.parseInt(cmd[2]);
                            int side3 = Integer.parseInt(cmd[3]);
                            triangle(side1, side2, side3);  // Call the method to draw a triangle
                            commands.add(command);
                        } else {
                            JOptionPane.showMessageDialog(null, "Invalid command! Three parameters as side lengths are needed");
                        }
                        validInstruction = true;
                        break;

                        
                     // Case for the "square" command
                    case "square":
                        if (cmd.length == 2) { 	// checks if the command has exactly two parts
                            int side = Integer.parseInt(cmd[1]);
                            square(side);  
                            commands.add(command);
                        } else {
                            JOptionPane.showMessageDialog(null, "Invalid command! One paramenter as  length is needed"); // Display an error message for incorrect parameter count
                        }
                        validInstruction = true;
                        break;
                        
                     // Case for the "circle" command
                    case "circle":  
                    	penDown();  
                        if (cmd.length == 2) {
                            int radius = Integer.parseInt(cmd[1]);
                            circle(radius);
                            commands.add(command);
                        } else {
                            JOptionPane.showMessageDialog(null, "Invalid command! Need 1 parameter as radius.");  // Display a message dialog indicating that the command is invalid because it requires one parameter, which is the radius.
                        }
                        validInstruction = true;
                        break;
                        
                     // Case for an empty command (no input) 
                    case "":
                    	break; 
                    default:
                    	JOptionPane.showMessageDialog(null, "Invalid command! '" + cmd[0] + "' is not available"); // Display an error message for unrecognized commands
		                validInstruction = true; 
		                break;
		                
                	}
                
                //print the entered command
                System.out.println(command);
            }
         // Handle the exception where too many parameters are provided
        } catch (ArrayIndexOutOfBoundsException e) {
            JOptionPane.showMessageDialog(null, "Invalid command! Too many parameters provided.");
            validInstruction = true;
         // Handle the exception where a non-integer value is entered
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid command! Please enter numeric values only.");
            validInstruction = true;
            
            
        }
    }
    
    //Calls a "superabout" method
    public void superAbout() {

    	super.about();
    }
    
    
  //Defines a method to draw author's name(Ridesha)
    public void about() {
    
    	reset();
		setTurtleSpeed(1);	//Sets the turtle speed.
		penUp();
		
		//R
		setStroke(5);
		forward(100);
        turnRight(90);
        forward(370);
        turnRight(90);
        
        penDown();
        setPenColour(Color.RED);
        forward(150);
        turnRight(90);
        for (int i = 0; i < 9; i++) {	 // Loop iterates 9 times.
            forward(17);
            turnRight(22);
        }
        turnRight(210);
        forward(95);
        turnLeft(48);
        penUp();
        
        //I        
        forward(65); // gaps between letter
        turnLeft();
        penDown();
        setPenColour(Color.WHITE);
        forward(150);
        turnLeft();
        penUp();
        forward(-40);	// Moves the turtle backward to position for the horizontal line
        penDown();
        forward(80);
        penUp();
        forward(-40);
        turnRight();
        forward(-150);
        turnLeft();
        forward(40);
        penDown();
        forward(-80);
        penUp();
        
        //D
        
        forward(-30); //gaps between letters
		setPenColour(Color.MAGENTA);
		turnRight(90);
		penDown();
		forward(150);
		turnRight();
		for (int i = 0; i < 11.2; i++) {  // Loops through the drawing process for approximately 11 iterations
			forward(22);
			turnRight(16); }
		
		
		//E
		penUp();
		turnRight(168);
		forward(125); //gaps between line
		turnLeft();
		penDown();
		setPenColour(Color.CYAN);
		forward(150);
		turnRight();
		forward(50);
		forward(-50);
		turnLeft();
		forward(-75);
		turnRight();
		forward(40);
		forward(-40);
		turnLeft();
		forward(-75);
		turnRight();
		forward(50);
		penUp();
		forward(30); // gaps between line
		
		
		//S
		setPenColour(Color.GREEN);

		turnRight(45);
		penDown();
		for (int i = 0; i < 12; i++) // Loops through the drawing process for first 12 iterations
		{
			forward(13);
			turnLeft(18);
		}
		for (int i = 0; i < 12; i++) // Loops through the drawing process for second 12 iterations
		{
			forward(13);
			turnRight(19);
		}
		
		//H
		setPenColour(Color.BLUE);
		penUp();
		turnLeft(57);
		forward(45); // gaps between line
		turnLeft(); 
		penDown();
		forward(-160);
		penUp();
		forward(80);
		turnRight();
		penDown();
		forward(80);
		turnLeft();
		forward(80);
		forward(-160); // Moves the turtle backward by a distance of 160 units
		penUp();
		
		//A
		setPenColour(Color.YELLOW);
		turnRight();
		forward(50); // gaps between line
		turnLeft(73);
		penDown();
		forward(160);
		turnLeft(35);
		forward(-170); // Moves the turtle backward by a distance of 170 units
		forward(80);
		turnLeft(74);
		forward(50);
		penUp();
		reset();		
		
   }

    
    // Method to draw an equilateral triangle with each side of length d.
    public void equiTriangle(int d) {
    	  
    	    penDown(); 
    	    
    	    // Loop to draw each side of the triangle
    	    for (int i = 0; i < 3; i++) {
    	        forward(d); 
    	        turnRight(120); 
    	    }
    	    
    	    // Wander around the edge of the triangle
    	    for (int i = 0; i < 3; i++) {
    	        forward(d); 
    	        turnRight(120); 
    	    }
    	    
    	    penUp(); 
    	}


    // Method to draw a triangle with side lengths e, f, and g
	public void triangle(int e, int f, int g) {
		reset();
		setStroke(3);
		// Convert side lengths to doubles for precision in calculations
		double a = (double) e;
		double b = (double) f;
		double c = (double) g;
		// Calculate cosine of angles B and C using Law of Cosines
		double cosB = (a * a + c * c - b * b) / (2 * a * c);
		double cosC = (a * a + b * b - c * c) / (2 * a * b);
		// Convert cosine values to degrees to get angles B and C
		double angleB = Math.toDegrees(Math.acos(cosB));
		double angleC = Math.toDegrees(Math.acos(cosC));
		// Convert angles to integers for turning functions
		int ang2 = (int) angleB;
		int ang3 = (int) angleC;
		 // Calculate angle A
		int y = 180 - ang2;
		int z = 180 - ang3;
		penUp();
		forward(100);
		turnLeft(90);
		penDown();
		forward(g);
		turnLeft(y);
		forward(e);
		turnLeft(z);
		forward(f);
		penUp();
		reset();
	}
	
	// Defines a method to draw a square with a specified side length.
    void square(int length) {
    	
        penDown(); 
        
        // Loop to draw each side of the square
        for (int i = 0; i < 4; i++) {
            forward(length); 
            turnRight(90); 
        }
        
        // Wander around the edge of the square
        for (int i = 0; i < 4; i++) {
            forward(length); 
            turnRight(90); 
        }
        
        penUp();
        
        reset();
        
    }
    
 // Method to draw a pattern consisting of circles and lines
    public void drawPattern() {
    	reset();
    	setStroke(2);
        for (int i = 0; i < 8; i++) {
            Color penColor = getRandomColor(); 
            setPenColour(penColor); 

            circle(80);
            turnLeft(45);
            forward(30);
        }
    }
    
    // Method to generate a random color
    private Color getRandomColor() {
        int red = (int) (Math.random() * 256);
        int green = (int) (Math.random() * 256);
        int blue = (int) (Math.random() * 256);
        return new Color(red, green, blue);
    }
    
}