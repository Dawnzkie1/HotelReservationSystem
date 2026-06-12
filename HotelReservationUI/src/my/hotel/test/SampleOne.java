package my.hotel.test;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class SampleOne extends javax.swing.JFrame {

	private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(SampleOne.class.getName());

	public SampleOne() {
		initCustomUI();
	}

	private void initCustomUI() {
		setTitle("HRMS Dashboard");
		setSize(1366, 768);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setUndecorated(false);

		JPanel mainPanel = new JPanel(new BorderLayout());

		// LEFT SIDEBAR
		JPanel sidebar = new JPanel();
		sidebar.setPreferredSize(new Dimension(230, 768));
		sidebar.setBackground(new Color(8, 26, 58));
		sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
		sidebar.setBorder(new EmptyBorder(20, 20, 20, 20));

		JLabel logo = new JLabel("HRMS");
		logo.setForeground(Color.WHITE);
		logo.setFont(new Font("Arial", Font.BOLD, 28));
		sidebar.add(logo);
		sidebar.add(Box.createRigidArea(new Dimension(0, 30)));

		String[] menus = {
			"Dashboard", "Reservations", "Room Management",
			"Guests", "Check In / Out", "Payments",
			"Reports", "Housekeeping", "Settings", "Users"
		};

		for (String menu : menus) {
			JButton btn = new JButton(menu);
			btn.setMaximumSize(new Dimension(180, 45));
			btn.setBackground(new Color(8, 26, 58));
			btn.setForeground(Color.WHITE);
			btn.setFocusPainted(false);
			btn.setBorderPainted(false);
			btn.setHorizontalAlignment(SwingConstants.LEFT);
			sidebar.add(btn);
			sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
		}

		// CENTER PANEL
		JPanel content = new JPanel(new BorderLayout());
		content.setBackground(new Color(245, 247, 250));

		// HEADER
		JPanel header = new JPanel(new BorderLayout());
		header.setPreferredSize(new Dimension(1000, 80));
		header.setBackground(Color.WHITE);
		header.setBorder(new EmptyBorder(20, 20, 20, 20));

		JLabel title = new JLabel("Dashboard");
		title.setFont(new Font("Arial", Font.BOLD, 30));

		JTextField search = new JTextField("Search...");
		search.setPreferredSize(new Dimension(250, 35));

		header.add(title, BorderLayout.WEST);
		header.add(search, BorderLayout.EAST);

		// BODY
		JPanel body = new JPanel();
		body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
		body.setBackground(new Color(245, 247, 250));
		body.setBorder(new EmptyBorder(20, 20, 20, 20));

		// STAT CARDS
		JPanel cards = new JPanel(new GridLayout(1, 4, 15, 15));
		cards.setBackground(new Color(245, 247, 250));

		cards.add(createCard("Total Rooms", "120", new Color(86, 120, 255)));
		cards.add(createCard("Checked In", "45", new Color(34, 197, 94)));
		cards.add(createCard("Reservations", "28", new Color(245, 158, 11)));
		cards.add(createCard("Total Guests", "72", new Color(168, 85, 247)));

		body.add(cards);
		body.add(Box.createRigidArea(new Dimension(0, 20)));

		// TABLE
		String[] columns = {"Reservation ID", "Guest", "Room", "Check In", "Check Out", "Status"};
		String[][] data = {
			{"RES-001", "John Smith", "102", "May 20", "May 22", "Checked In"},
			{"RES-002", "Emma Johnson", "208", "May 20", "May 21", "Confirmed"},
			{"RES-003", "Michael Brown", "305", "May 21", "May 23", "Pending"}
		};

		JTable table = new JTable(new DefaultTableModel(data, columns));
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setPreferredSize(new Dimension(900, 250));

		JPanel tablePanel = new JPanel(new BorderLayout());
		tablePanel.setBackground(Color.WHITE);
		tablePanel.setBorder(new EmptyBorder(15, 15, 15, 15));
		tablePanel.add(new JLabel("Recent Reservations"), BorderLayout.NORTH);
		tablePanel.add(scrollPane, BorderLayout.CENTER);

		body.add(tablePanel);

		content.add(header, BorderLayout.NORTH);
		content.add(body, BorderLayout.CENTER);

		mainPanel.add(sidebar, BorderLayout.WEST);
		mainPanel.add(content, BorderLayout.CENTER);

		add(mainPanel);
	}

	private JPanel createCard(String title, String value, Color color) {
		JPanel panel = new JPanel();
		panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
		panel.setBackground(Color.WHITE);
		panel.setBorder(new EmptyBorder(20, 20, 20, 20));

		JLabel lblTitle = new JLabel(title);
		lblTitle.setFont(new Font("Arial", Font.PLAIN, 16));

		JLabel lblValue = new JLabel(value);
		lblValue.setFont(new Font("Arial", Font.BOLD, 28));
		lblValue.setForeground(color);

		panel.add(lblTitle);
		panel.add(Box.createRigidArea(new Dimension(0, 10)));
		panel.add(lblValue);

		return panel;
	}

	@SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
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
		java.awt.EventQueue.invokeLater(() -> new SampleOne().setVisible(true));
	}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
