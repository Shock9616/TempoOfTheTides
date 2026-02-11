import javax.imageio.ImageIO;
import java.awt.*;
import java.io.File;
import java.io.IOException;

public class Character {
    private UI.Position pos;
    private String name; // "main" or "enemy"
    private boolean key = false; // default no key
    private boolean isAnimating = false; // default is not animating
    private Image characterImage;

    public static final String main = "main";
    public static final String enemy = "enemy";

    public void setPos(UI.Position pos) { this.pos = pos;}
    public void setName(String name) { this.name = name;}
    public void setKey(boolean key) { this.key = key;}
    public void setIsAnimating(boolean isAnimating) { this.isAnimating = isAnimating;}
    public UI.Position getPos() { return this.pos;}
    public String getName() { return this.name;}
    public boolean getKey() {return this.key;}
    public boolean getIsAnimating() {return this.isAnimating;}
    public Image getCharacterImage() {return this.characterImage;}

    public Character(UI.Position pos, String name) {
        this.pos = pos;
        this.name = name;
        try{
            if(name.equals(main)) {
                String path = "Design/Figures/Characters/mainCharacter.png";
                this.characterImage = ImageIO.read(new File(path));
            }else if(name.equals(enemy)){
                String path = "Design/Figures/Characters/enemy.png";
                this.characterImage = ImageIO.read(new File(path));
            }else throw new IllegalArgumentException("Character name error");
        }catch(IOException e){
            System.err.println("Error loading background");
        }
    }
}
