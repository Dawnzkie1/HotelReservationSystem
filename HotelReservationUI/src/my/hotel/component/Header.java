package my.hotel.component;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.Timer;

public class Header extends javax.swing.JPanel {

	public Header() {
		initComponents();
		dt();
		times();
		sideBarToggle();

		setOpaque(false);
	}

	@SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        sideBar = new javax.swing.JLabel();
        date_lb = new javax.swing.JLabel();
        time_lb = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(255, 255, 255));

        sideBar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/my/hotel/icons/menu.png"))); // NOI18N
        sideBar.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 5, 5, 5));

        date_lb.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        date_lb.setForeground(new java.awt.Color(102, 102, 102));
        date_lb.setText("0");

        time_lb.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        time_lb.setForeground(new java.awt.Color(102, 102, 102));
        time_lb.setText("0");

        jLabel3.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(102, 102, 102));
        jLabel3.setText("Dashboard");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 164, Short.MAX_VALUE)
                .addComponent(date_lb, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(time_lb, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(158, 158, 158)
                .addComponent(sideBar))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(4, 4, 4)
                .addComponent(sideBar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(2, 2, 2))
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(date_lb)
                    .addComponent(time_lb))
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

	public void sideBarToggle() {
		sideBar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

		sideBar.addMouseListener(new java.awt.event.MouseAdapter() {

			@Override
			public void mouseClicked(java.awt.event.MouseEvent evt) {

				if (eventSideBar != null) {
					eventSideBar.toggle();
				}
			}

			@Override
			public void mouseEntered(java.awt.event.MouseEvent evt) {
				sideBar.setOpaque(true);
				sideBar.setBackground(new java.awt.Color(220, 220, 255));
				sideBar.repaint();
			}

			@Override
			public void mouseExited(java.awt.event.MouseEvent evt) {
				sideBar.setOpaque(false);
				sideBar.repaint();
			}
		});
	}

	public interface EventSideBar {

		void toggle();
	}

	private EventSideBar eventSideBar;

	public void setEventSideBar(EventSideBar event) {
		this.eventSideBar = event;
	}

	public void dt() {

		Date d = new Date();

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy MMM dd");

		String dd = sdf.format(d);
		date_lb.setText(dd);

	}

	Timer t;
	SimpleDateFormat st;

	public void times() {

		t = new Timer(0, new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				//throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.

				Date dt = new Date();
				st = new SimpleDateFormat("hh:mm:ss a");

				String tt = st.format(dt);
				time_lb.setText(tt);

			}
		});

		t.start();

	}

	@Override
	protected void paintComponent(Graphics g) {

		Graphics2D g2 = (Graphics2D) g;
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2.setColor(getBackground());
		g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
		g2.fillRect(0, 0, 25, getHeight());
		g2.fillRect(getWidth() - 25, getHeight() - 25, getWidth(), getHeight());
		super.paintComponent(g);
	}


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel date_lb;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel sideBar;
    private javax.swing.JLabel time_lb;
    // End of variables declaration//GEN-END:variables
}
