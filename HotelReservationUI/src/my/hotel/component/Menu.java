package my.hotel.component;

import java.awt.Color;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.lang.classfile.Superclass;
import javax.swing.JFrame;
import java.io.File;
import my.hotel.event.EventMenuSelected;
import my.hotel.model.Model_Menu;

public class Menu extends javax.swing.JPanel {
	private EventMenuSelected event;
	
	public void addEventMenuSelected(EventMenuSelected event) {
		this.event = event;
		listMenu2.addEventMenuSelected(event);
	}
	
	
	public Menu() {
		initComponents();
		setOpaque(false);
		listMenu2.setOpaque(false);
		init();
		font1();
		

	}
	
	private void init() {
		listMenu2.addItem(new Model_Menu("1", "Dashboard", Model_Menu.MenuType.MENU));
		listMenu2.addItem(new Model_Menu("add-file", "Add Reservation", Model_Menu.MenuType.MENU));
		listMenu2.addItem(new Model_Menu("search (2)", "View Reservation", Model_Menu.MenuType.MENU));
		listMenu2.addItem(new Model_Menu("sync", "Update / Check-in", Model_Menu.MenuType.MENU));
		listMenu2.addItem(new Model_Menu("reservation", "Cancel Reservation", Model_Menu.MenuType.MENU));
		listMenu2.addItem(new Model_Menu("", " ", Model_Menu.MenuType.EMPTY));
		listMenu2.addItem(new Model_Menu("", " ", Model_Menu.MenuType.EMPTY));
		listMenu2.addItem(new Model_Menu("", " ", Model_Menu.MenuType.EMPTY));
		listMenu2.addItem(new Model_Menu("", " ", Model_Menu.MenuType.EMPTY));
		listMenu2.addItem(new Model_Menu("", " ", Model_Menu.MenuType.EMPTY));
		listMenu2.addItem(new Model_Menu("", " ", Model_Menu.MenuType.EMPTY));
		listMenu2.addItem(new Model_Menu("", " ", Model_Menu.MenuType.EMPTY));
		listMenu2.addItem(new Model_Menu("", " ", Model_Menu.MenuType.EMPTY));
		listMenu2.addItem(new Model_Menu("", " ", Model_Menu.MenuType.EMPTY));
		listMenu2.addItem(new Model_Menu("", " ", Model_Menu.MenuType.EMPTY));
		listMenu2.addItem(new Model_Menu("", " ", Model_Menu.MenuType.EMPTY));
		listMenu2.addItem(new Model_Menu("", " ", Model_Menu.MenuType.EMPTY));
		listMenu2.addItem(new Model_Menu("", "SYSTEM", Model_Menu.MenuType.TITLE));
		listMenu2.addItem(new Model_Menu("9", "More", Model_Menu.MenuType.MENU));
		listMenu2.addItem(new Model_Menu("10", "Logout", Model_Menu.MenuType.MENU));
		listMenu2.addItem(new Model_Menu("", " ", Model_Menu.MenuType.EMPTY));
		
	}
	
	public void font1() {
		try {
			File fontStyle = new File("src/my/hotel/fonts/SacrificeDemo-8Ox1B.ttf");
			Font font = Font.createFont(Font.TRUETYPE_FONT, fontStyle).deriveFont(32f);
			jTitle.setFont(font);
		} catch (Exception e) {
			e.printStackTrace();
		}
	
	
	
	}
	
	

	@SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelMoving = new javax.swing.JPanel();
        jTitle = new javax.swing.JLabel();
        listMenu2 = new my.hotel.swing.ListMenu<>();

        setPreferredSize(new java.awt.Dimension(215, 454));

        panelMoving.setOpaque(false);

        jTitle.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jTitle.setForeground(new java.awt.Color(225, 177, 55));
        jTitle.setIcon(new javax.swing.ImageIcon(getClass().getResource("/my/hotel/icons/logohotel.png"))); // NOI18N
        jTitle.setText("Roomify");

        javax.swing.GroupLayout panelMovingLayout = new javax.swing.GroupLayout(panelMoving);
        panelMoving.setLayout(panelMovingLayout);
        panelMovingLayout.setHorizontalGroup(
            panelMovingLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMovingLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTitle, javax.swing.GroupLayout.DEFAULT_SIZE, 203, Short.MAX_VALUE)
                .addContainerGap())
        );
        panelMovingLayout.setVerticalGroup(
            panelMovingLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMovingLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 60, Short.MAX_VALUE)
                .addGap(15, 15, 15))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelMoving, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(listMenu2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panelMoving, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(listMenu2, javax.swing.GroupLayout.DEFAULT_SIZE, 367, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

	@Override
	protected void paintChildren(Graphics g) {
		Graphics2D g2 = (Graphics2D) g;
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		GradientPaint g3 = new GradientPaint(0, 0, Color.decode("#4B79A1"), 0, getHeight(), Color.decode("#283E51"));
		g2.setPaint(g3);
		g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
		g2.fillRect(getWidth() - 20, 0, getWidth(), getHeight());
		super.paintChildren(g);

	}

	private int x;
	private int y;

	public void initMoving(JFrame frame) {
		panelMoving.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				x = e.getX();
				y = e.getY();
			}
		});

		panelMoving.addMouseMotionListener(new MouseMotionAdapter() {
			@Override
			public void mouseDragged(MouseEvent e) {
				frame.setLocation(e.getXOnScreen() - x, e.getYOnScreen() - y);
			}

		});

	}


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jTitle;
    private my.hotel.swing.ListMenu<String> listMenu2;
    private javax.swing.JPanel panelMoving;
    // End of variables declaration//GEN-END:variables
}
