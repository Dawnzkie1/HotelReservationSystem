package my.hotel.form;

import java.sql.*;
import javax.swing.JOptionPane;
import my.hotel.database.MyConnection;
import my.hotel.model.Reservations;
import my.hotel.model.StatusType;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Form_Cancel extends javax.swing.JPanel {

	private Reservations store = Reservations.getInstance();
	private MyConnection db = new MyConnection();

	int foundReservationId = -1;

	int id;
	String name;
	String rType;
	int rNum;

	String check;

	public Form_Cancel() {
		initComponents();
	}

	@SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelBorder1 = new my.hotel.swing.PanelBorder();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        guestTXTfield1 = new my.hotel.swing.GuestTXTfield();
        btnFind = new javax.swing.JButton();
        jSeparator1 = new javax.swing.JSeparator();
        panelBorder31 = new my.hotel.swing.PanelBorder3();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        lbID = new javax.swing.JLabel();
        Gname = new javax.swing.JLabel();
        gRoom = new javax.swing.JLabel();
        gDates = new javax.swing.JLabel();
        gStatus = new javax.swing.JLabel();
        jBill = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        cbReason = new javax.swing.JComboBox<>();
        btnCancel = new javax.swing.JButton();
        btnDelData = new javax.swing.JButton();
        reservIDtxt = new my.hotel.swing.GuestIDTXTfield1();
        jLabel9 = new javax.swing.JLabel();
        panelBorder2 = new my.hotel.swing.PanelBorder();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        panelBorder3 = new my.hotel.swing.PanelBorder();
        jLabel11 = new javax.swing.JLabel();

        panelBorder1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel1.setText("Cancel / Delete Reservation");

        jLabel2.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel2.setText("Search Reservation");

        btnFind.setBackground(new java.awt.Color(204, 204, 255));
        btnFind.setText("Find Reservation");
        btnFind.addActionListener(this::btnFindActionPerformed);

        panelBorder31.setForeground(new java.awt.Color(255, 51, 102));

        jLabel3.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Reservation Found  — ");

        jLabel4.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Guest:");

        jLabel5.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Room:");

        jLabel6.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Dates:");

        jLabel7.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Status:");

        jLabel8.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Total Bill:");

        lbID.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lbID.setForeground(new java.awt.Color(255, 255, 255));
        lbID.setText("-------");

        Gname.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        Gname.setForeground(new java.awt.Color(255, 255, 255));
        Gname.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        Gname.setText("-------");

        gRoom.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        gRoom.setForeground(new java.awt.Color(255, 255, 255));
        gRoom.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        gRoom.setText("-------");

        gDates.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        gDates.setForeground(new java.awt.Color(255, 255, 255));
        gDates.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        gDates.setText("-------");

        gStatus.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        gStatus.setForeground(new java.awt.Color(255, 255, 255));
        gStatus.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        gStatus.setText("-------");

        jBill.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        jBill.setForeground(new java.awt.Color(255, 255, 255));
        jBill.setText("-------");

        jLabel10.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("ID");

        javax.swing.GroupLayout panelBorder31Layout = new javax.swing.GroupLayout(panelBorder31);
        panelBorder31.setLayout(panelBorder31Layout);
        panelBorder31Layout.setHorizontalGroup(
            panelBorder31Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder31Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(panelBorder31Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelBorder31Layout.createSequentialGroup()
                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(gRoom))
                    .addGroup(panelBorder31Layout.createSequentialGroup()
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(Gname))
                    .addGroup(panelBorder31Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbID))
                    .addGroup(panelBorder31Layout.createSequentialGroup()
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(gDates))
                    .addGroup(panelBorder31Layout.createSequentialGroup()
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(gStatus))
                    .addGroup(panelBorder31Layout.createSequentialGroup()
                        .addComponent(jLabel8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jBill)))
                .addGap(21, 21, 21))
        );
        panelBorder31Layout.setVerticalGroup(
            panelBorder31Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder31Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(panelBorder31Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(lbID)
                    .addComponent(jLabel10))
                .addGap(34, 34, 34)
                .addGroup(panelBorder31Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(Gname))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelBorder31Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(gRoom))
                .addGap(12, 12, 12)
                .addGroup(panelBorder31Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(gDates))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
                .addGroup(panelBorder31Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(gStatus))
                .addGap(18, 18, 18)
                .addGroup(panelBorder31Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(jBill))
                .addGap(35, 35, 35))
        );

        jLabel15.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel15.setText("Reason for Cancellation");

        cbReason.setBackground(new java.awt.Color(204, 204, 255));
        cbReason.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Guest requested cancellation", "No-show", "Booking error", "Room maintenance required", "Other" }));

        btnCancel.setBackground(new java.awt.Color(204, 204, 255));
        btnCancel.setText("Confirm Cancellation");
        btnCancel.addActionListener(this::btnCancelActionPerformed);

        btnDelData.setBackground(new java.awt.Color(204, 204, 255));
        btnDelData.setText("Delete Data");
        btnDelData.addActionListener(this::btnDelDataActionPerformed);

        reservIDtxt.addActionListener(this::reservIDtxtActionPerformed);

        jLabel9.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel9.setText("or");

        javax.swing.GroupLayout panelBorder1Layout = new javax.swing.GroupLayout(panelBorder1);
        panelBorder1.setLayout(panelBorder1Layout);
        panelBorder1Layout.setHorizontalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addGap(70, 70, 70)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jSeparator1)
                    .addComponent(panelBorder31, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(cbReason, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(panelBorder1Layout.createSequentialGroup()
                        .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelBorder1Layout.createSequentialGroup()
                                .addComponent(btnCancel)
                                .addGap(49, 49, 49)
                                .addComponent(btnDelData, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel15)
                            .addComponent(btnFind)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2)
                            .addGroup(panelBorder1Layout.createSequentialGroup()
                                .addComponent(guestTXTfield1, javax.swing.GroupLayout.PREFERRED_SIZE, 214, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel9)
                                .addGap(18, 18, 18)
                                .addComponent(reservIDtxt, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 12, Short.MAX_VALUE)))
                .addGap(95, 95, 95))
        );
        panelBorder1Layout.setVerticalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(guestTXTfield1, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(reservIDtxt, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnFind, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelBorder31, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel15)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(cbReason, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDelData, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(199, Short.MAX_VALUE))
        );

        panelBorder2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel16.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel16.setText("Cancellation Policy");

        jLabel17.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        jLabel17.setText("Cancelling a Reserved room: No charge, room becomes Available.");

        jLabel18.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        jLabel18.setText("Cancelling an Occupied room: Guest still billed for nights used. Room becomes Available.");

        jLabel19.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        jLabel19.setText("Checked-out reservations cannot be cancelled — use view-only mode. ");

        javax.swing.GroupLayout panelBorder2Layout = new javax.swing.GroupLayout(panelBorder2);
        panelBorder2.setLayout(panelBorder2Layout);
        panelBorder2Layout.setHorizontalGroup(
            panelBorder2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder2Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(panelBorder2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel19)
                    .addComponent(jLabel18)
                    .addComponent(jLabel17)
                    .addComponent(jLabel16))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelBorder2Layout.setVerticalGroup(
            panelBorder2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder2Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel16)
                .addGap(42, 42, 42)
                .addComponent(jLabel17)
                .addGap(18, 18, 18)
                .addComponent(jLabel18)
                .addGap(18, 18, 18)
                .addComponent(jLabel19)
                .addContainerGap(59, Short.MAX_VALUE))
        );

        panelBorder3.setBackground(new java.awt.Color(255, 255, 255));

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/my/hotel/icons/new123.png"))); // NOI18N

        javax.swing.GroupLayout panelBorder3Layout = new javax.swing.GroupLayout(panelBorder3);
        panelBorder3.setLayout(panelBorder3Layout);
        panelBorder3Layout.setHorizontalGroup(
            panelBorder3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBorder3Layout.createSequentialGroup()
                .addGap(0, 42, Short.MAX_VALUE)
                .addComponent(jLabel11))
        );
        panelBorder3Layout.setVerticalGroup(
            panelBorder3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panelBorder1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelBorder2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelBorder3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(panelBorder2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(panelBorder3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(panelBorder1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelActionPerformed
		System.out.println("Status find123: " + check);

		if (check.equals("CANCELLED")) {
			JOptionPane.showMessageDialog(null, "Reservation already CANCELLED.", "CANCELLATION", JOptionPane.WARNING_MESSAGE);
			return;
		}

		if (foundReservationId == -1) {
			JOptionPane.showMessageDialog(null, "Please find a reservation first.", "No Reservation", JOptionPane.WARNING_MESSAGE);
			return;
		}

		String currentStatus = gStatus.getText();

		if (currentStatus.equalsIgnoreCase("CHECKED_OUT")) {
			JOptionPane.showMessageDialog(null,
					"Checked-out reservations cannot be cancelled.",
					"Not Allowed", JOptionPane.WARNING_MESSAGE);
			return;
		}

		String reason = cbReason.getSelectedItem().toString();

		int confirm = JOptionPane.showConfirmDialog(null,
				"Cancel reservation #" + foundReservationId + "?\nReason: " + reason,
				"Confirm Cancellation", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

		if (confirm != JOptionPane.YES_OPTION) {
			return;
		}

		try {

			Connection con = db.getConnection();
			System.out.println("Update data - CANCELLED Reservation");

			//	int id1 = Integer.parseInt(lbID.getText());
			PreparedStatement pst = con.prepareStatement(
					"UPDATE guest_information SET status = 'CANCELLED' WHERE id = ?"
			);
			pst.setInt(1, foundReservationId);
			//pst.setInt(0, foundReservationId);
			pst.executeUpdate();

			String roomNum = gRoom.getText();
			store.getOccupiedRooms().remove(roomNum);

			store.loadFromDatabase();

			JOptionPane.showMessageDialog(null,
					"Reservation cancelled. Room " + roomNum + " is now available.",
					"Cancelled", JOptionPane.INFORMATION_MESSAGE);

			foundReservationId = -1;
			lbID.setText("------");
			Gname.setText("------");
			gRoom.setText("------");
			gDates.setText("------");
			gStatus.setText("------");
			jBill.setText("------");
			guestTXTfield1.setText("");
			System.out.println(pst);

		} catch (SQLException e) {
			JOptionPane.showMessageDialog(null, "DB Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		}


    }//GEN-LAST:event_btnCancelActionPerformed

    private void btnFindActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFindActionPerformed

		String searchName = guestTXTfield1.getText().trim();
		String reservID = reservIDtxt.getText().trim();

		// Allow either name OR id — at least one must be filled
		if (searchName.isEmpty() && reservID.isEmpty()) {
			JOptionPane.showMessageDialog(null,
					"Please enter a guest name or reservation ID to search.",
					"Missing Input", JOptionPane.WARNING_MESSAGE);
			return;
		}

		try {
			Connection con = db.getConnection();

			PreparedStatement pst;

			// Case 1 — both name and ID are filled
			if (!searchName.isEmpty() && !reservID.isEmpty()) {
				int rID = Integer.parseInt(reservID);
				pst = con.prepareStatement(
						"SELECT * FROM guest_information WHERE id = ? AND guestName LIKE ?"
				);
				pst.setInt(1, rID);
				pst.setString(2, "%" + searchName + "%");

				// Case 2 — only ID is filled
			}
			else if (!reservID.isEmpty()) {
				int rID = Integer.parseInt(reservID);
				pst = con.prepareStatement(
						"SELECT * FROM guest_information WHERE id = ?"
				);
				pst.setInt(1, rID);

				// Case 3 — only name is filled
			}
			else {
				pst = con.prepareStatement(
						"SELECT * FROM guest_information WHERE guestName LIKE ?"
				);
				pst.setString(1, "%" + searchName + "%");
			}

			ResultSet rs = pst.executeQuery();

			if (rs.next()) {
				foundReservationId = rs.getInt("id");
				lbID.setText(String.valueOf(foundReservationId));
				Gname.setText(rs.getString("guestName"));
				gRoom.setText(rs.getString("roomNumber"));
				gDates.setText(rs.getString("checkin") + " → " + rs.getString("checkout"));
				gStatus.setText(rs.getString("status"));
				jBill.setText("₱" + String.format("%.2f", rs.getDouble("total")));
				check = rs.getString("status");
			}
			else {
				JOptionPane.showMessageDialog(null,
						"No reservation found.",
						"Not Found", JOptionPane.INFORMATION_MESSAGE);
				foundReservationId = -1;
			}

		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(null,
					"Reservation ID must be a number.",
					"Invalid ID", JOptionPane.WARNING_MESSAGE);
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(null,
					"DB Error: " + e.getMessage(),
					"Error", JOptionPane.ERROR_MESSAGE);
		}
    }//GEN-LAST:event_btnFindActionPerformed

    private void btnDelDataActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDelDataActionPerformed

		JOptionPane.showMessageDialog(null, "Data will be permanently deleted!", "Warning!", JOptionPane.WARNING_MESSAGE);

		if (foundReservationId == -1) {
			JOptionPane.showMessageDialog(null,
					"Please find a reservation first.",
					"No Reservation", JOptionPane.WARNING_MESSAGE);
			return;
		}

		int confirm = JOptionPane.showConfirmDialog(null,
				"Permanently DELETE reservation #" + foundReservationId + " for " + Gname.getText() + "?\n"
				+ "This cannot be undone!",
				"Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

		if (confirm != JOptionPane.YES_OPTION) {
			return;
		}

		try {
			Connection con = db.getConnection();

			System.out.println("DELETE data - Delete Reservation");

			PreparedStatement pst = con.prepareStatement(
					"DELETE FROM guest_information WHERE id = ?"
			);
			pst.setInt(1, foundReservationId);
			pst.executeUpdate();

			String roomNum = gRoom.getText();

			store.getOccupiedRooms().remove(roomNum);
			store.loadFromDatabase();

			JOptionPane.showMessageDialog(null,
					"Reservation #" + foundReservationId + " has been permanently deleted.",
					"Deleted", JOptionPane.INFORMATION_MESSAGE);

			foundReservationId = -1;
			lbID.setText("0");
			Gname.setText("Name");
			gRoom.setText("##");
			gDates.setText("yyyy-MM-dd");
			gStatus.setText("occ");
			jBill.setText("1000");
			guestTXTfield1.setText("");

		} catch (SQLException e) {
			JOptionPane.showMessageDialog(null,
					"Delete Error: " + e.getMessage(),
					"Error", JOptionPane.ERROR_MESSAGE);
		}


    }//GEN-LAST:event_btnDelDataActionPerformed

    private void reservIDtxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_reservIDtxtActionPerformed
		// TODO add your handling code here:
    }//GEN-LAST:event_reservIDtxtActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Gname;
    private javax.swing.JButton btnCancel;
    private javax.swing.JButton btnDelData;
    private javax.swing.JButton btnFind;
    private javax.swing.JComboBox<String> cbReason;
    private javax.swing.JLabel gDates;
    private javax.swing.JLabel gRoom;
    private javax.swing.JLabel gStatus;
    private my.hotel.swing.GuestTXTfield guestTXTfield1;
    private javax.swing.JLabel jBill;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JLabel lbID;
    private my.hotel.swing.PanelBorder panelBorder1;
    private my.hotel.swing.PanelBorder panelBorder2;
    private my.hotel.swing.PanelBorder panelBorder3;
    private my.hotel.swing.PanelBorder3 panelBorder31;
    private my.hotel.swing.GuestIDTXTfield1 reservIDtxt;
    // End of variables declaration//GEN-END:variables
}
