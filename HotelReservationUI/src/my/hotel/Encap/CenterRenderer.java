
package my.hotel.Encap;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.SwingConstants;

public class CenterRenderer extends DefaultTableCellRenderer {
    public CenterRenderer() {
		setFont(new  Font("sansserif", 1, 12));
        setHorizontalAlignment(SwingConstants.CENTER);
    }
	
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		g.setColor(new Color(230, 230, 230));
		g.drawLine(0, getHeight() - 1, getWidth(), getHeight() - 1);
	}
	
}
