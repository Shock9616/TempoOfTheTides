import java.util.Random;
public class Movement {
    //in java swing, y-axis mark downward as positive

    //move randomly (for enemies object)
    public static void moveRandomly(Character c){
        Random rand = new Random();
        int direction = rand.nextInt(4);
        switch(direction){
            case 0:
                moveUp(c);
                break;
            case 1:
                moveDown(c);
                break;
            case 2:
                moveLeft(c);
                break;
            case 3:
                moveRight(c);
                break;
            default:
                break;
        }
    }

    //move upward: (x, y-1)
    public static void moveUp(Character c) {
        if(c.getIsAnimating()) return;
        UI.Position pos = c.getPos();
        c.setPos(new UI.Position(pos.x, pos.y - 1));
        Touch.touch(c, pos);
        c.setIsAnimating(true);
    }

    //move downward: (x, y+1)
    public static void moveDown(Character c) {
        if(c.getIsAnimating()) return;
        UI.Position pos = c.getPos();
        c.setPos(new UI.Position(pos.x, pos.y + 1));
        Touch.touch(c, pos);
    }

    //move left: (x-1, y)
    public static void moveLeft(Character c) {
        if(c.getIsAnimating()) return;
        UI.Position pos = c.getPos();
        c.setPos(new UI.Position(pos.x - 1, pos.y));
        Touch.touch(c, pos);
        c.setIsAnimating(true);
    }

    //move right: (x+1, yy)
    public static void moveRight(Character c) {
        if(c.getIsAnimating()) return;
        UI.Position pos = c.getPos();
        c.setPos(new UI.Position(pos.x + 1, pos.y));
        Touch.touch(c, pos);
        c.setIsAnimating(true);
    }
}
