import java.lang.IllegalArgumentException;
public class Touch {
    static void touch(Character c, UI.Position original){
        //check which kind of character it is
        if(c.getName().equals(Character.main)){
            //Use the character position to calculate and find which kind of cell is it
            //normal, barriers, reward, trap
        }else if(c.getName().equals(Character.enemy)){
            //Use the character position to calculate and find which kind of cell is it
            //normal, barriers, trap
        }else{
            throw new IllegalArgumentException("Character name error");
        }
    }
    //declare each kind of touch as a function one-by-one
    //ex: barries:
    //If is wall, move character back to original position
    //If is door, check the existence of key and so on
    //call the function of these two situation in Anime class
    private void isBarries(Character c, UI.Position original){}
}
