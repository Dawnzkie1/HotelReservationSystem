package my.hotel.main;

import java.awt.Color;
import javax.swing.JComponent;
import javax.swing.JOptionPane;
import my.hotel.component.Header;
import my.hotel.event.EventMenuSelected;
import my.hotel.form.Form_AddGuest;
import my.hotel.form.Form_View;
import my.hotel.form.Form_Cancel;
import my.hotel.form.Form_Home;
import my.hotel.form.Form_Updated;
import my.hotel.model.Reservations;
import my.hotel.swing.ScrollBar;

public class MainDashboard extends javax.swing.JFrame {

	private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MainDashboard.class.getName());

	private Form_Home home;
	private Form_AddGuest form1;
	private Form_View form2;
	private Form_Updated form3;
	private Form_Cancel form4;
	private Reservations store = Reservations.getInstance();
	private SeeTable table1;

	public MainDashboard() {
		initComponents();

		setBackground(new Color(0, 0, 0, 0));
		home = new Form_Home();
		form1 = new Form_AddGuest();
		form2 = new Form_View();
		form3 = new Form_Updated();
		form4 = new Form_Cancel();
		table1 = new SeeTable();
		menu.initMoving(MainDashboard.this);

		header2.setEventSideBar(new Header.EventSideBar() {
			@Override
			public void toggle() {
				
				menu.setVisible(!menu.isVisible());
				mainPanel.revalidate();
				mainPanel.repaint();
			}
		});

		//sp.setVerticalScrollBar(new ScrollBar());
		menu.addEventMenuSelected(new EventMenuSelected() {
			@Override
			public void selected(int index) {
				if (index == 0) {
					store.loadFromDatabase();
					home.refreshDashboard();
					setForm(home);
				}
				else if (index == 1) {
					setForm(form1);
				}
				else if (index == 2) {
					form2.loadTableData();
					setForm(form2);
				}
				else if (index == 3) {
					form3.loadTableData();
					setForm(form3);
				}
				else if (index == 4) {
					setForm(form4);
				}
				else if (index == 18) {

					table1.loadTableData();
					table1.setVisible(true);

				}
				else if (index == 19) {
					LoginForm login = new LoginForm();
					JOptionPane.showMessageDialog(null, "Are you sure!" ,"Logout...", JOptionPane.PLAIN_MESSAGE);
					login.setVisible(true);
					dispose();
				}
			}

		});
		setForm(new Form_Home());
	}

	public void triggerDashboardRefresh() {
		home.refreshDashboard();
	}

	private void setForm(JComponent com) {
		mainPanel.removeAll();
		mainPanel.add(com);
		mainPanel.repaint();
		mainPanel.revalidate();
	}

	@SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelBorder1 = new my.hotel.swing.PanelBorder();
        menu = new my.hotel.component.Menu();
        header2 = new my.hotel.component.Header();
        mainPanel = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        header2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        mainPanel.setOpaque(false);
        mainPanel.setLayout(new java.awt.BorderLayout());

        javax.swing.GroupLayout panelBorder1Layout = new javax.swing.GroupLayout(panelBorder1);
        panelBorder1.setLayout(panelBorder1Layout);
        panelBorder1Layout.setHorizontalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addComponent(menu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(header2, javax.swing.GroupLayout.DEFAULT_SIZE, 1263, Short.MAX_VALUE)
                    .addGroup(panelBorder1Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())))
        );
        panelBorder1Layout.setVerticalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(menu, javax.swing.GroupLayout.DEFAULT_SIZE, 822, Short.MAX_VALUE)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addComponent(header2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelBorder1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panelBorder1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

	public static void main(String args[]) {
		/* Set the Nimbus look and feel */
		//<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
		/* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
		 */
		try {
			for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
				if ("Nimbus".equals(info.getName())) {
					javax.swing.UIManager.setLookAndFeel(info.getClassName());
					break;
				}
			}
		} catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
			logger.log(java.util.logging.Level.SEVERE, null, ex);
		}
		//</editor-fold>

		/* Create and display the form */
		java.awt.EventQueue.invokeLater(() -> new MainDashboard().setVisible(true));
	}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private my.hotel.component.Header header2;
    private javax.swing.JPanel mainPanel;
    private my.hotel.component.Menu menu;
    private my.hotel.swing.PanelBorder panelBorder1;
    // End of variables declaration//GEN-END:variables
}
