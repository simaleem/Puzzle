import javax.swing.*;
import java.awt.*;

public class PuzzleFrame extends JFrame {

    public  PuzzleFrame(String frameName)
    {
        super(frameName);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        pack();

        PuzzlePanel p = new PuzzlePanel();
        Insets frameInsets = getInsets();

        int frameWidth = p.getWidth() + (frameInsets.left + frameInsets.right);
        int frameHeight = p.getHeight() + (frameInsets.top + frameInsets.bottom);

        setPreferredSize(new Dimension(frameWidth, frameHeight));
        setLayout(null);

        add(p);
        pack();
        setVisible(true);
    }


}

