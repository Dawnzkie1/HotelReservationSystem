package my.hotel.main;

import my.hotel.database.MyConnection;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import my.hotel.Encap.CenterHeaderRenderer;
import my.hotel.Encap.CenterRenderer;

public class SeeTable extends javax.swing.JFrame {

	private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(SeeTable.class.getName());

	MyConnection db = new MyConnection();
	CenterRenderer centerRenderer = new CenterRenderer();

	public SeeTable() {
		initComponents();
		loadTableData();
		
		
		
		
		JTableHeader header = seetableView.getTableHeader();
		header.setDefaultRenderer(new CenterHeaderRenderer());
		
		for (int i = 0; i < seetableView.getColumnCount(); i++) {
			seetableView.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
		}
	}

		public void loadTableData() {

		try {

			Connection con = db.getConnection();
			System.out.println("Load table data - SeeTable");

			String sql = "SELECT * FROM guest_information";

			PreparedStatement pst = con.prepareStatement(sql);

			ResultSet rs = pst.executeQuery();

			DefaultTableModel model = (DefaultTableModel) seetableView.getModel();

			model.setRowCount(0);

			while (rs.next()) {

				model.addRow(new Object[]{
					rs.getInt("id"),
					rs.getString("guestName"),
					//rs.getString("contact"),
					rs.getInt("roomNumber"),
					//rs.getString("roomType"),
					//rs.getInt("roomRate"),
					//rs.getString("checkin"),
					//rs.getString("checkout"),
					//rs.getInt("nights"),
					//rs.getDouble("total"),
					rs.getString("status")

				});

			}

		} catch (SQLException e) {

			JOptionPane.showMessageDialog(null, "Load Error: " + e.getMessage());

		}

	}

	@SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelBorder31 = new my.hotel.swing.PanelBorder3();
        jScrollPane1 = new javax.swing.JScrollPane();
        seetableView = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Guest list");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosed(java.awt.event.WindowEvent evt) {
                formWindowClosed(evt);
            }
        });

        seetableView.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        seetableView.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        seetableView.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Guest Name", "Room No.", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        seetableView.setGridColor(new java.awt.Color(204, 204, 255));
        seetableView.getTableHeader().setResizingAllowed(false);
        seetableView.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(seetableView);
        if (seetableView.getColumnModel().getColumnCount() > 0) {
            seetableView.getColumnModel().getColumn(0).setResizable(false);
            seetableView.getColumnModel().getColumn(0).setPreferredWidth(10);
            seetableView.getColumnModel().getColumn(1).setResizable(false);
            seetableView.getColumnModel().getColumn(1).setPreferredWidth(100);
            seetableView.getColumnModel().getColumn(2).setResizable(false);
            seetableView.getColumnModel().getColumn(2).setPreferredWidth(15);
            seetableView.getColumnModel().getColumn(3).setResizable(false);
            seetableView.getColumnModel().getColumn(3).setPreferredWidth(60);
        }

        javax.swing.GroupLayout panelBorder31Layout = new javax.swing.GroupLayout(panelBorder31);
        panelBorder31.setLayout(panelBorder31Layout);
        panelBorder31Layout.setHorizontalGroup(
            panelBorder31Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder31Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 353, Short.MAX_VALUE)
                .addContainerGap())
        );
        panelBorder31Layout.setVerticalGroup(
            panelBorder31Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder31Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 563, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelBorder31, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelBorder31, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void formWindowClosed(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosed
        this.dispose();
    }//GEN-LAST:event_formWindowClosed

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
		java.awt.EventQueue.invokeLater(() -> new SeeTable().setVisible(true));
	}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane jScrollPane1;
    private my.hotel.swing.PanelBorder3 panelBorder31;
    private javax.swing.JTable seetableView;
    // End of variables declaration//GEN-END:variables
}
