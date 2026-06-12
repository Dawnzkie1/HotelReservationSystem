package my.hotel.form;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;
import my.hotel.database.MyConnection;
import java.sql.SQLException;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.JTableHeader;
import my.hotel.Encap.CenterHeaderRenderer;
import my.hotel.Encap.CenterRenderer;

public class Form_View extends javax.swing.JPanel {

	MyConnection db = new MyConnection();
	CenterRenderer centerRenderer = new CenterRenderer();

	public Form_View() {
		initComponents();
		loadTableData();

		JTableHeader header = tableView.getTableHeader();

		header.setDefaultRenderer(new CenterHeaderRenderer());

		for (int i = 0; i < tableView.getColumnCount(); i++) {
			tableView.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
		}
	}

	public void addDataRow(int id, String name, String contact, String roomNum, String type, int rate, String checkin, String Checkout, int night, double total) {

		DefaultTableModel model = (DefaultTableModel) tableView.getModel();

		model.addRow(new Object[]{id, name, contact, roomNum, type, rate, checkin, Checkout, night, total});

	}

	public void loadTableData() {

		try {

			Connection con = db.getConnection();
			System.out.println("Load table data - View Reservation");

			String sql = "SELECT * FROM guest_information";

			PreparedStatement pst = con.prepareStatement(sql);

			ResultSet rs = pst.executeQuery();

			DefaultTableModel model = (DefaultTableModel) tableView.getModel();

			model.setRowCount(0);

			while (rs.next()) {

				model.addRow(new Object[]{
					rs.getInt("id"),
					rs.getString("guestName"),
					rs.getString("contact"),
					rs.getInt("roomNumber"),
					rs.getString("roomType"),
					rs.getInt("roomRate"),
					rs.getString("checkin"),
					rs.getString("checkout"),
					rs.getInt("nights"),
					rs.getDouble("total"),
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

        panelBorder1 = new my.hotel.swing.PanelBorder();
        panelBorder2 = new my.hotel.swing.PanelBorder();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableView = new javax.swing.JTable();
        panelBorder21 = new my.hotel.swing.PanelBorder2();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        searchTXTfield2 = new my.hotel.swing.SearchNameTXTfield();
        searchRoomNumberTXTfield1 = new my.hotel.swing.SearchRoomNumberTXTfield();
        jLabel3 = new javax.swing.JLabel();
        jfilter = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        checkinTXTfield1 = new my.hotel.swing.CheckinTXTfield();
        jLabel5 = new javax.swing.JLabel();
        btnSearch = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        searchID = new my.hotel.swing.searchTXTfield1();
        panelBorder3 = new my.hotel.swing.PanelBorder();

        setPreferredSize(new java.awt.Dimension(1020, 612));

        panelBorder2.setBackground(new java.awt.Color(255, 255, 255));

        tableView.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        tableView.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        tableView.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Reservation ID", "Guest Name", "Contact", "Room No.", "Room Type", "Room Rate", "Check In", "Check Out", "Nights Stayed", "Total Bill", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tableView);

        javax.swing.GroupLayout panelBorder2Layout = new javax.swing.GroupLayout(panelBorder2);
        panelBorder2.setLayout(panelBorder2Layout);
        panelBorder2Layout.setHorizontalGroup(
            panelBorder2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1)
                .addContainerGap())
        );
        panelBorder2Layout.setVerticalGroup(
            panelBorder2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 475, Short.MAX_VALUE)
                .addContainerGap())
        );

        jLabel1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Search Reservation");

        jLabel2.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(204, 204, 204));
        jLabel2.setText("Reservation ID");

        searchTXTfield2.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));

        searchRoomNumberTXTfield1.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));

        jLabel3.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(204, 204, 204));
        jLabel3.setText("Room Number");

        jfilter.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All", "Standard", "Deluxe", "Suite" }));
        jfilter.addActionListener(this::jfilterActionPerformed);

        jLabel4.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(204, 204, 204));
        jLabel4.setText("Filter");

        checkinTXTfield1.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));

        jLabel5.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(204, 204, 204));
        jLabel5.setText("Date Range");

        btnSearch.setBackground(new java.awt.Color(204, 204, 255));
        btnSearch.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        btnSearch.setIcon(new javax.swing.ImageIcon(getClass().getResource("/my/hotel/icons/magnifying-glass.png"))); // NOI18N
        btnSearch.setText("Search");
        btnSearch.addActionListener(this::btnSearchActionPerformed);

        jLabel6.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(204, 204, 204));
        jLabel6.setText("Guest Name");

        searchID.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        searchID.addActionListener(this::searchIDActionPerformed);

        javax.swing.GroupLayout panelBorder21Layout = new javax.swing.GroupLayout(panelBorder21);
        panelBorder21.setLayout(panelBorder21Layout);
        panelBorder21Layout.setHorizontalGroup(
            panelBorder21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSeparator1, javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(panelBorder21Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(panelBorder21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelBorder21Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addGroup(panelBorder21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(searchID, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(panelBorder21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6)
                            .addComponent(searchTXTfield2, javax.swing.GroupLayout.PREFERRED_SIZE, 311, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(panelBorder21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(searchRoomNumberTXTfield1, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3))
                        .addGap(18, 18, 18)
                        .addGroup(panelBorder21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(checkinTXTfield1, javax.swing.GroupLayout.PREFERRED_SIZE, 226, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5))
                        .addGap(18, 18, 18)
                        .addGroup(panelBorder21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelBorder21Layout.createSequentialGroup()
                                .addComponent(jfilter, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnSearch))
                            .addComponent(jLabel4)))
                    .addComponent(jLabel1))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelBorder21Layout.setVerticalGroup(
            panelBorder21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder21Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(9, 9, 9)
                .addGroup(panelBorder21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4)
                    .addComponent(jLabel5)
                    .addComponent(jLabel6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelBorder21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(searchTXTfield2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelBorder21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(searchRoomNumberTXTfield1, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(checkinTXTfield1, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jfilter, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(searchID, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(30, Short.MAX_VALUE))
        );

        panelBorder3.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout panelBorder3Layout = new javax.swing.GroupLayout(panelBorder3);
        panelBorder3.setLayout(panelBorder3Layout);
        panelBorder3Layout.setHorizontalGroup(
            panelBorder3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        panelBorder3Layout.setVerticalGroup(
            panelBorder3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout panelBorder1Layout = new javax.swing.GroupLayout(panelBorder1);
        panelBorder1.setLayout(panelBorder1Layout);
        panelBorder1Layout.setHorizontalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelBorder3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelBorder21, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelBorder2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        panelBorder1Layout.setVerticalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panelBorder21, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(panelBorder2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelBorder3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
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
    }// </editor-fold>//GEN-END:initComponents

    private void jfilterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jfilterActionPerformed
		// TODO add your handling code here:
    }//GEN-LAST:event_jfilterActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
		String name = searchTXTfield2.getText().trim();
		String room = searchRoomNumberTXTfield1.getText().trim();
		String dateRange = checkinTXTfield1.getText().trim();
		String type = jfilter.getSelectedItem().toString();
		String id = searchID.getText().trim();
		
		//int id1 = Integer.parseInt(id);

		StringBuilder sql = new StringBuilder("SELECT * FROM guest_information WHERE 1=1");

		List<String> params = new java.util.ArrayList<>();

		if (!id.isEmpty()) {
			sql.append(" AND id LIKE ?");
			params.add(id);
		}
		if (!name.isEmpty()) {
			sql.append(" AND guestName LIKE ?");
			params.add("%" + name + "%");
		}
		if (!room.isEmpty()) {
			sql.append(" AND roomNumber = ?");
			params.add(room);
		}
		if (!dateRange.isEmpty()) {
			sql.append(" AND checkin = ?");
			params.add(dateRange);
		}
		
		/*if (!id.isEmpty()) {
			sql.append(" AND id = ?");
			params.add(id);
		}*/
	

		if (!type.equals("All")) {
			sql.append(" AND roomType = ?");
			params.add(type);
		}

		try {
			
			Connection con = db.getConnection();
			PreparedStatement pst = con.prepareStatement(sql.toString());
			
			System.out.println("Search Data - View Reservation");
			
			for (int i = 0; i < params.size(); i++) {
				pst.setString(i + 1, params.get(i));
				
			}

			ResultSet rs = pst.executeQuery();

			DefaultTableModel model = (DefaultTableModel) tableView.getModel();
			model.setRowCount(0);
			while (rs.next()) {
				model.addRow(new Object[]{
					rs.getInt("id"),
					rs.getString("guestName"),
					rs.getString("contact"),
					rs.getInt("roomNumber"),
					rs.getString("roomType"),
					rs.getInt("roomRate"),
					rs.getString("checkin"),
					rs.getString("checkout"),
					rs.getInt("nights"),
					rs.getDouble("total"),
					rs.getString("status")
				});
			}
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(null, "Search Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		}
    }//GEN-LAST:event_btnSearchActionPerformed

    private void searchIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchIDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_searchIDActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnSearch;
    private my.hotel.swing.CheckinTXTfield checkinTXTfield1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JComboBox<String> jfilter;
    private my.hotel.swing.PanelBorder panelBorder1;
    private my.hotel.swing.PanelBorder panelBorder2;
    private my.hotel.swing.PanelBorder2 panelBorder21;
    private my.hotel.swing.PanelBorder panelBorder3;
    private my.hotel.swing.searchTXTfield1 searchID;
    private my.hotel.swing.SearchRoomNumberTXTfield searchRoomNumberTXTfield1;
    private my.hotel.swing.SearchNameTXTfield searchTXTfield2;
    private javax.swing.JTable tableView;
    // End of variables declaration//GEN-END:variables
}
