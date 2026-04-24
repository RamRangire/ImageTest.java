import java.awt.*;
import java.awt.event.*;

class ImageTest extends Frame
{

Image img;
public ImageTest(String title)
{
super(title);
img = Toolkit.getDefaultToolkit().getImage("Image/player.png.jpeg");

setSize(500,500);
setVisible(true);
}
public void paint(Graphics g)
{
	g.drawImage(img,100,100,this);
}

public static void main (String[] args)
{

new ImageTest("Loading image");

  }

}