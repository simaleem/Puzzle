import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;
import javax.imageio.ImageIO;
public class PuzzlePanel extends JPanel implements MouseListener {
    public static final int EMPTY = 0;
    public static final int[][] base= {{1,2,3,4},
            {5,6,7,8},
            {9,10,11,12},
            {13,14,15,EMPTY}};
    private static boolean numbers;
    private static boolean image;
    private static boolean isWon;
    private static int[][] grid;
    private static int count;
    private BufferedImage buffer;
   private BufferedImage nature1;
    private BufferedImage nature2;
    private BufferedImage nature3;
    private BufferedImage nature4;
    private BufferedImage nature5;
    private BufferedImage nature6;
    private BufferedImage nature7;
    private BufferedImage nature8;
    private BufferedImage nature9;
    private BufferedImage nature10;
    private BufferedImage nature11;
    private BufferedImage nature12;
    private BufferedImage nature13;
    private BufferedImage nature14;
    private BufferedImage nature15;
    private BufferedImage black;

    public  PuzzlePanel()
    {

        super();
        numbers = true;
        image = false;
        setSize(500, 600);
        buffer = new BufferedImage(getWidth(), getHeight(), BufferedImage.TYPE_4BYTE_ABGR);
        grid = new int[4][4];
        count = 0;
        isWon = false;
        newGame();
        addMouseListener(this);
        try {
            nature1 = ImageIO.read(new File("/Users/simraaleem/IdeaProjects/datastructures/Puzzle/image_part_001.png"));
            nature2 = ImageIO.read(new File("/Users/simraaleem/IdeaProjects/datastructures/Puzzle/image_part_002.png"));
            nature3 = ImageIO.read(new File("/Users/simraaleem/IdeaProjects/datastructures/Puzzle/image_part_003.png"));
            nature4 = ImageIO.read(new File("/Users/simraaleem/IdeaProjects/datastructures/Puzzle/image_part_004.png"));
            nature5 = ImageIO.read(new File("/Users/simraaleem/IdeaProjects/datastructures/Puzzle/image_part_005.png"));
            nature6 = ImageIO.read(new File("/Users/simraaleem/IdeaProjects/datastructures/Puzzle/image_part_006.png"));
            nature7 = ImageIO.read(new File("/Users/simraaleem/IdeaProjects/datastructures/Puzzle/image_part_007.png"));
            nature8 = ImageIO.read(new File("/Users/simraaleem/IdeaProjects/datastructures/Puzzle/image_part_008.png"));
            nature9 = ImageIO.read(new File("/Users/simraaleem/IdeaProjects/datastructures/Puzzle/image_part_009.png"));
            nature10 = ImageIO.read(new File("/Users/simraaleem/IdeaProjects/datastructures/Puzzle/image_part_010.png"));
            nature11 = ImageIO.read(new File("/Users/simraaleem/IdeaProjects/datastructures/Puzzle/image_part_011.png"));
            nature12 = ImageIO.read(new File("/Users/simraaleem/IdeaProjects/datastructures/Puzzle/image_part_012.png"));
            nature13 = ImageIO.read(new File("/Users/simraaleem/IdeaProjects/datastructures/Puzzle/image_part_013.png"));
            nature14 = ImageIO.read(new File("/Users/simraaleem/IdeaProjects/datastructures/Puzzle/image_part_014.png"));
            nature15 = ImageIO.read(new File("/Users/simraaleem/IdeaProjects/datastructures/Puzzle/image_part_015.png"));
            black = ImageIO.read(new File("/Users/simraaleem/IdeaProjects/datastructures/Puzzle/images.png"));

        }
        catch(Exception e)
        {
            System.out.println("h");
            e.printStackTrace();
        }
    }

    public static void newGame()
    {
        fillGrid();
        count = 0;
        isWon = false;
    }

    public static void oneMove()
    {
        //find empty squre if rcf == epty

        int emptyr = 0;
        int emptyc = 0;


        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if(grid[r][c] == EMPTY)
                {
                   emptyr = r;
                   emptyc = c;
                }
            }
        }

        ArrayList<Integer> validRow = new ArrayList<>();

        ArrayList<Integer> validCol = new ArrayList<>();

        int[] xChange = new int[]{0,0,1,-1};
        int[] yChange = new int[]{1,-1,0,0};
        for (int i = 0; i < xChange.length; i++) {
            int newX = emptyr +xChange[i];
            int newY = emptyc + yChange[i];
            if(isValid(newX,newY))
            {
                validRow.add(newX);
                validCol.add(newY);

            }
        }
        int index = (int)(Math.random()*validCol.size());
        swap(emptyr,emptyc,validRow.get(index),validCol.get(index));
    }

    public static void swap(int r1, int c1, int r2, int c2)
    {
        int temp = grid[r1][c1];
        grid[r1][c1] = grid[r2][c2];
        grid[r2][c2] = temp;

    }

    public static boolean isValid(int r, int c)
    {
        if(r<0 || r>=grid.length)
        {
            return false;
        }
        if(c<0 || c>=grid[0].length)
            return false;

        return true;
    }

    public static void fillGrid()
    {
        //make always solvable rand move 1000 times after making normal grid
        if(numbers) {

            for (int r = 0; r < grid.length; r++) {
                for (int c = 0; c < grid[0].length; c++) {
                    grid[c][r] = base[r][c];
                }
            }


            for (int j = 0; j < 1000; j++) {
               oneMove();
            }
        }


    }

    public void paint(Graphics g) {
        Graphics bg = buffer.getGraphics();
        bg.setColor(new Color(167, 205, 106));
        bg.fillRect(0, 0, getWidth(), getHeight());
        bg.setColor(new Color(255, 239, 213));
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                bg.fillRect(r * 90 + 70, c * 90 + 190, 80, 80);
            }
        }

        bg.setColor(new Color(0, 49, 83));
        //moves
        bg.fillRect(400, 90, 80, 40);
        bg.setColor(Color.WHITE);
        Font myFont = new Font("typewriter", Font.BOLD, 12);
        bg.setFont(myFont);
        bg.drawString("Moves: " + count, 405, 112);

        //new game
        bg.setColor(new Color(0, 49, 83));
        //moves
        bg.fillRect(50, 90, 90, 40);
        bg.setColor(Color.WHITE);
        bg.drawString("New Game", 55, 112);

        //type of game
        bg.setColor(Color.gray);
        bg.fillRect(410, 30, 70, 30);
        bg.setColor(new Color(0, 49, 83));
        myFont = new Font("typewriter", Font.BOLD, 10);
        bg.setFont(myFont);
        if (numbers) {
            bg.fillRect(410, 30, 30, 30);
            bg.setColor(Color.WHITE);
            bg.drawString("Nums", 411, 45);
        } else if (image) {
            bg.fillRect(450, 30, 30, 30);
            bg.setColor(Color.WHITE);
            bg.drawString("Image", 451, 45);
        }

        if (numbers) {
            //display numbers

            String temp = String.valueOf(0);
            myFont = new Font("typewriter", Font.BOLD, 35);
            bg.setFont(myFont);
            for (int r = 0; r < grid.length; r++) {
                for (int c = 0; c < grid[0].length; c++) {
                    if (grid[r][c] == EMPTY)
                        temp = "";
                    else {
                        temp = grid[r][c] + "";
                        bg.setColor(new Color(204, 136, 153));
                        bg.fillRect(r * 90 + 80, c * 90 + 200, 60, 60);
                    }
                    bg.setColor(Color.WHITE);
                    bg.drawString(temp, r * 90 + 93, c * 90 + 235);
                }
            }
        }

        if (image) {
            for (int r = 0; r < grid.length; r++) {
                for (int c = 0; c < grid[0].length; c++) {
                    if (grid[r][c] == EMPTY)
                        bg.drawImage(black, r * 90 + 70, c * 90 + 190, 80, 80, null);
                    else if (grid[r][c] == 1)
                        bg.drawImage(nature1, r * 90 + 70, c * 90 + 190, 80, 80, null);
                    else if (grid[r][c] == 2)
                        bg.drawImage(nature2, r * 90 + 70, c * 90 + 190, 80, 80, null);
                    else if (grid[r][c] == 3)
                        bg.drawImage(nature3, r * 90 + 70, c * 90 + 190, 80, 80, null);
                    else if (grid[r][c] == 4)
                        bg.drawImage(nature4, r * 90 + 70, c * 90 + 190, 80, 80, null);
                    else if (grid[r][c] == 5)
                        bg.drawImage(nature5, r * 90 + 70, c * 90 + 190, 80, 80, null);
                    else if (grid[r][c] == 6)
                        bg.drawImage(nature6, r * 90 + 70, c * 90 + 190, 80, 80, null);
                    else if (grid[r][c] == 7)
                        bg.drawImage(nature7, r * 90 + 70, c * 90 + 190, 80, 80, null);
                    else if (grid[r][c] == 8)
                        bg.drawImage(nature8, r * 90 + 70, c * 90 + 190, 80, 80, null);
                    else if (grid[r][c] == 9)
                        bg.drawImage(nature9, r * 90 + 70, c * 90 + 190, 80, 80, null);
                    else if (grid[r][c] == 10)
                        bg.drawImage(nature10, r * 90 + 70, c * 90 + 190, 80, 80, null);
                    else if (grid[r][c] == 11)
                        bg.drawImage(nature11, r * 90 + 70, c * 90 + 190, 80, 80, null);
                    else if (grid[r][c] == 12)
                        bg.drawImage(nature12, r * 90 + 70, c * 90 + 190, 80, 80, null);
                    else if (grid[r][c] == 13)
                        bg.drawImage(nature13, r * 90 + 70, c * 90 + 190, 80, 80, null);
                    else if (grid[r][c] == 14)
                        bg.drawImage(nature14, r * 90 + 70, c * 90 + 190, 80, 80, null);
                    else if (grid[r][c] == 15)
                        bg.drawImage(nature15, r * 90 + 70, c * 90 + 190, 80, 80, null);
                }
            }
        }


            //if solved
            int cont = 0;
            for (int r = 0; r < grid.length; r++) {
                for (int c = 0; c < grid[0].length; c++) {
                    if (grid[c][r] == base[r][c])
                        cont++;
                }
            }

            if (cont == 16) {
                isWon = true;
                myFont = new Font("typewriter", Font.BOLD, 20);
                bg.setFont(myFont);
                bg.setColor(Color.BLACK);

                bg.drawString("Good Job! You Finished in " + count + " moves!", 70, 565);

            }


            g.drawImage(buffer, 0, 0, null);
            repaint();
    }



    @Override
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {
        int r = e.getX();
        int c = e.getY();
        if(isWon)
        {
            if(r>=50 && r<=140 && c>=90 && c<= 130)
            {
                newGame();
            }
            if(r>=410 && r<=440 && c>=30 && c<= 60)
            {
                numbers = false;
                image = true;
            }

            if(r>=450 && r<=480 && c>=30 && c<= 60)
            {
                image = false;
                numbers = true;
            }

            return;
        }

        int emptyr = 0;
        int emptyc = 0;
        for (int x = 0; x < grid.length; x++) {
            for (int  y= 0; y < grid[0].length; y++) {
                if(grid[x][y] == EMPTY)
                {
                     emptyr = x;
                     emptyc = y;
                }
            }
        }
        r = (r-80)/90;
        c = (c-200)/90;

            if(isValid(r,c))
            {
                if(r+1== emptyr &&  c == emptyc) {
                    swap(emptyr, emptyc, r, c);
                    count++;
                }
                else if(r-1== emptyr &&  c == emptyc) {
                    swap(emptyr, emptyc, r, c);
                    count++;
                }
                else if(r== emptyr &&  c+1 == emptyc) {
                    swap(emptyr, emptyc, r, c);
                    count++;
                }
                else if(r== emptyr &&  c-1 == emptyc) {
                    swap(emptyr, emptyc, r, c);
                    count++;
                }

            }


        // buttons
        r = e.getX();
            c = e.getY();
        if((r>=50 && r<=140 && c>=90 && c<= 130) && isWon)
        {
            newGame();
        }

        if(r>=410 && r<=440 && c>=30 && c<= 60)
        {
            numbers = false;
            image = true;
        }

        if(r>=450 && r<=480 && c>=30 && c<= 60)
        {
            image = false;
            numbers = true;
        }



    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }
}


