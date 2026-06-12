
package my.hotel.Encap;

import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.JLabel;
import javax.swing.table.JTableHeader;


public class CenterHeaderRenderer extends DefaultTableCellRenderer{
	public CenterHeaderRenderer() {
        // Center the text
        setHorizontalAlignment(JLabel.CENTER);
    }
}
