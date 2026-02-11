import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class UI extends JPanel implements KeyListener{
    //singleton pattern
    private static UI ui = null;

    //basic variables
    private int score;
    private Image background;
    private Character mainCharacter;
    private ArrayList<Character> enemies;
    private ArrayList<cell> cells;

    //support moving logic
    private boolean keyProcessing = false;

    //support typing logic
    private boolean isTyping = false;
    private String userInput = "";

    //getter and setter
    public int getscore(){return this.score;}
    public Character getMainCharacter(){return this.mainCharacter;}
    public ArrayList<Character> getEnemies(){return this.enemies;}
    public void setScore(int score){this.score = score;}

    //position struct
    public static class Position {
        int x;
        int y;
        Position(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    //cell struct
    public static class cell {
        //number of pixels on length and width
        private static int length = 0; //default length
        private static int width = 0;//default width

        //cell position
        private final Position pos;

        //type code describe which kind of cell it is. 0: normal, 1: wall, 2: door, 3:reward, 4: trap
        private int typeCode;

        public cell(int length, int width, int typeCode,  Position pos) {
            this.length = length;
            this.width = width;
            this.typeCode = typeCode;
            this.pos = pos;
        }

        //getter and setter
        public int getLength() { return length;}
        public int getWidth() { return width;}
        public int getTypeCode() { return typeCode;}
        public Position getPos() { return pos;}
        void setTypeCode(int typeCode) { this.typeCode = typeCode;}
    }

    private UI() {
        try{
            String path = "Design/Figures/Map/background.png";
            this.background = ImageIO.read(new File(path));
        }catch(IOException e){
            System.err.println("Error loading background");
        }
        this.score = 0;
        mainCharacter = new Character(new Position(0,0), Character.main);
        enemies = new ArrayList<>();
        cells = new ArrayList<>();
        this.addKeyListener(this);
        this.setPreferredSize(new Dimension(800,600)); //I randomly set 600 X 800 pixels
        this.setFocusable(true);
        this.requestFocusInWindow();
    }

    public static UI getInstance() {
        if (ui == null) ui = new UI();
        return ui;
    }

    @Override
    public void keyPressed(KeyEvent e){
        if(isTyping) return;
        if(keyProcessing) return;
        int code = e.getKeyCode();
        switch (code){
            case KeyEvent.VK_UP:
            case KeyEvent.VK_W:
                Movement.moveUp(mainCharacter);
                break;
            case KeyEvent.VK_DOWN:
            case KeyEvent.VK_S:
                Movement.moveDown(mainCharacter);
                break;
            case KeyEvent.VK_LEFT:
            case KeyEvent.VK_A:
                Movement.moveLeft(mainCharacter);
                break;
            case KeyEvent.VK_RIGHT:
            case KeyEvent.VK_D:
                Movement.moveRight(mainCharacter);
                break;
            default:
                break;
        }
        keyProcessing = true;
    }

    @Override
    public void keyReleased(KeyEvent e) { keyProcessing = false;}

    @Override
    public void keyTyped(KeyEvent e) {
        if(isTyping){
            //typing character
            char c = e.getKeyChar();

            //Backspace, enter, and normal typing check
            if (c == KeyEvent.VK_BACK_SPACE) {
                if (userInput.length() > 0)
                    userInput = userInput.substring(0, userInput.length() - 1);
            }else if (c == KeyEvent.VK_ENTER) {
                isTyping = false;
                // add printing logic here
            }else if (java.lang.Character.isDefined(c) && userInput.length() < 10) {
                userInput += c;
            }
        repaint();
        }
    }

    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);

        //draw background
        if(this.background != null) g.drawImage(this.background, 0, 0, getWidth(), getHeight(), this);

        //map.draw(g);

        //draw cells
        if(cells != null){
            for(cell c: cells){
                switch(c.typeCode){
                    case 0:
                        //nothing for normal
                        break;
                    case 1:
                        //wall
                        break;
                    case 2:
                        //door
                        break;
                    case 3:
                        //reward
                        break;
                    case 4:
                        //trap
                        break;
                }
            }
        }

        //draw main character
        if(mainCharacter != null){
            int x = mainCharacter.getPos().x * cell.length; // random set
            int y = mainCharacter.getPos().y * cell.width;
            g.drawImage(mainCharacter.getCharacterImage(), x, y, cell.length, cell.width, this);
        }

        //draw enemies
        if(enemies != null){
            for(Character c : enemies){
                if(c != null){
                    int x = c.getPos().x * cell.length;
                    int y = c.getPos().y * cell.width;
                    g.drawImage(c.getCharacterImage(), x, y, cell.length, cell.width, this);
                }
            }
        }

        //draw words
        if(isTyping){
            g.setColor(java.awt.Color.black);
            //setting words format
            g.setFont(new Font("Arial", Font.BOLD, 30)); //random set
            //add commond like "Input: "
            g.drawString("" + userInput, 50, 50);
        }
    }

    //create cells
    public void cellsDeclare(int numOfNormal, int numOfTrap, int numOfReward){

    }

    //create enemies
    public void enemiesDeclare(int num){

    }
}
