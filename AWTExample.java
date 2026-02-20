import java.awt.*;

// Extending the Frame class
public class AWTExample extends Frame {
    
    AWTExample() {
        // Creating a simple button
        Button b = new Button("Click Me");
        
        // Setting the button's position and size (x, y, width, height)
        b.setBounds(100, 100, 80, 30);
        
        // Adding the button to the frame
        add(b);
        
        // Setting frame properties
        setSize(300, 300);       // Sets width and height
        setTitle("AWT Frame");   // Sets the title bar text
        setLayout(null);         // Using no layout manager for absolute positioning
        setVisible(true);        // Makes the frame visible
    }

    public static void main(String args[]) {
        // Creating an instance of the class to display the frame
        new AWTExample();
    }
}
