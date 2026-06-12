package my.hotel.form;

//import my.hotel.Guest.RoomNumberRenderer;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JOptionPane;
import my.hotel.Encap.NightsStayed;
import my.hotel.swing.CheckinTXTfield;
import java.util.HashSet;
import java.util.Set;
import my.hotel.database.MyConnection;
import my.hotel.model.Reservations;
import my.hotel.model.StatusType;
import my.hotel.swing.ScrollBar;
import my.hotel.database.MyConnection;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.text.TableView;
import my.hotel.Encap.CenterHeaderRenderer;
import my.hotel.Encap.CenterRenderer;
import my.hotel.form.Form_View;

public class Form_Updated extends javax.swing.JPanel {

	MyConnection db = new MyConnection();
	CenterRenderer centerRenderer = new CenterRenderer();

	private Reservations store = Reservations.getInstance();
	private int selectedID = -1;

	public Form_Updated() {
		initComponents();
		loadTableData();
		

		JTableHeader header = tableView2.getTableHeader();

		header.setDefaultRenderer(new CenterHeaderRenderer());

		for (int i = 0; i < tableView2.getColumnCount(); i++) {
			tableView2.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
		}

		//jScrollPane1.setVerticalScrollBar(new ScrollBar());
		roomNumberUpdated.setRenderer(new RoomNumberRenderer(store.getOccupiedRooms()));
		roomNumberUpdated.addActionListener(e -> {
			String selected = roomNumberUpdated.getSelectedItem().toString();
			if (store.getOccupiedRooms().contains(selected)) {
				for (int i = 0; i < roomNumberUpdated.getItemCount(); i++) {
					if (!store.getOccupiedRooms().contains(roomNumberUpdated.getItemAt(i).toString())) {
						roomNumberUpdated.setSelectedIndex(i);
						break;
					}
				}
			}
		});

	}



	private void freeRoom(String roomNumber) {
		if (store.getOccupiedRooms().contains(roomNumber)) {
			store.getOccupiedRooms().remove(roomNumber);

			int roomNum = Integer.parseInt(roomNumber);
			int insertIndex = 0;
			for (int i = 0; i < this.roomNumberUpdated.getItemCount(); i++) {
				int existing = Integer.parseInt(this.roomNumberUpdated.getItemAt(i).toString());
				if (roomNum > existing) {
					insertIndex = i + 1;
				}
			}
			this.roomNumberUpdated.insertItemAt(roomNumber, insertIndex);

			JOptionPane.showMessageDialog(null,
					"Room " + roomNumber + " is now available.",
					"Room Freed",
					JOptionPane.INFORMATION_MESSAGE);
		}
	}

	public void loadTableData() {
		try {
			Connection con = db.getConnection();
			System.out.println("SELECT Data - LoadTableData()");

			PreparedStatement pst = con.prepareStatement("SELECT * FROM guest_information ORDER BY id DESC");
			ResultSet rs = pst.executeQuery();
			DefaultTableModel model = (DefaultTableModel) tableView2.getModel();
			model.setRowCount(0);
			while (rs.next()) {
				model.addRow(new Object[]{
					rs.getInt("id"),
					rs.getString("guestName"),
					rs.getString("contact"),
					rs.getString("roomNumber"),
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
			JOptionPane.showMessageDialog(null, "Load Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	@SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jInternalFrame1 = new javax.swing.JInternalFrame();
        jSeparator3 = new javax.swing.JSeparator();
        panelBorder1 = new my.hotel.swing.PanelBorder();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        contactNumber = new my.hotel.swing.ContactTXTfield();
        jLabel5 = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel6 = new javax.swing.JLabel();
        roomType = new javax.swing.JComboBox<>();
        roomNumberUpdated = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        checkIn = new my.hotel.swing.CheckinTXTfield();
        checkOut = new my.hotel.swing.CheckoutTXTfield();
        btnSaveReserv = new javax.swing.JButton();
        btnCheckin = new javax.swing.JButton();
        jLabel10 = new javax.swing.JLabel();
        numNight = new javax.swing.JTextField();
        firstName = new my.hotel.swing.FirstNameTXTfield();
        btnCheckout = new javax.swing.JButton();
        panelBorder2 = new my.hotel.swing.PanelBorder();
        jSeparator1 = new javax.swing.JSeparator();
        lbTotal1 = new javax.swing.JLabel();
        lbRoom = new javax.swing.JLabel();
        lbNight = new javax.swing.JLabel();
        lbSub = new javax.swing.JLabel();
        lbTax = new javax.swing.JLabel();
        lbRoom1 = new javax.swing.JLabel();
        lbNight1 = new javax.swing.JLabel();
        lbSub1 = new javax.swing.JLabel();
        lbTax1 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        lbTotal = new javax.swing.JLabel();
        lbRoom2 = new javax.swing.JLabel();
        panelBorder3 = new my.hotel.swing.PanelBorder();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        in1 = new javax.swing.JLabel();
        out1 = new javax.swing.JLabel();
        panelBorder4 = new my.hotel.swing.PanelBorder();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableView2 = new javax.swing.JTable();

        jInternalFrame1.setVisible(true);

        javax.swing.GroupLayout jInternalFrame1Layout = new javax.swing.GroupLayout(jInternalFrame1.getContentPane());
        jInternalFrame1.getContentPane().setLayout(jInternalFrame1Layout);
        jInternalFrame1Layout.setHorizontalGroup(
            jInternalFrame1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jInternalFrame1Layout.setVerticalGroup(
            jInternalFrame1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        panelBorder1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel1.setText("Room & Dates");

        jLabel2.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(135, 135, 135));
        jLabel2.setText("Guest Name");

        jLabel4.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(135, 135, 135));
        jLabel4.setText("Contact Number");

        jLabel5.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel5.setText("Update Reservation");

        jLabel6.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(135, 135, 135));
        jLabel6.setText("Room Type");

        roomType.setBackground(new java.awt.Color(204, 204, 255));
        roomType.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        roomType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Standard Room — ₱1,500/night", "Deluxe Room — ₱2,500/night", "Suite — ₱4,000/night" }));
        roomType.setBorder(javax.swing.BorderFactory.createCompoundBorder());
        roomType.addActionListener(this::roomTypeActionPerformed);

        roomNumberUpdated.setBackground(new java.awt.Color(204, 204, 255));
        roomNumberUpdated.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        roomNumberUpdated.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "100", "101", "102", "103", "104", "105", "106", "107", "108", "109", "110", "111", "112", "113", "114", "115", "116", "117", "118", "119", "120" }));
        roomNumberUpdated.setBorder(javax.swing.BorderFactory.createCompoundBorder());
        roomNumberUpdated.addActionListener(this::roomNumberUpdatedActionPerformed);

        jLabel7.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(135, 135, 135));
        jLabel7.setText("Room Number");

        jLabel8.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(135, 135, 135));
        jLabel8.setText("Check-in Date");

        jLabel9.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(135, 135, 135));
        jLabel9.setText("Check-out Date");

        btnSaveReserv.setBackground(new java.awt.Color(204, 204, 255));
        btnSaveReserv.setText("Update Reservation");
        btnSaveReserv.addActionListener(this::btnSaveReservActionPerformed);

        btnCheckin.setBackground(new java.awt.Color(204, 204, 255));
        btnCheckin.setText("Check-In");
        btnCheckin.addActionListener(this::btnCheckinActionPerformed);

        jLabel10.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(135, 135, 135));
        jLabel10.setText("Total nights");

        numNight.setDisabledTextColor(new java.awt.Color(0, 0, 0));
        numNight.setEnabled(false);

        btnCheckout.setBackground(new java.awt.Color(204, 204, 255));
        btnCheckout.setText("Check-Out");
        btnCheckout.addActionListener(this::btnCheckoutActionPerformed);

        javax.swing.GroupLayout panelBorder1Layout = new javax.swing.GroupLayout(panelBorder1);
        panelBorder1.setLayout(panelBorder1Layout);
        panelBorder1Layout.setHorizontalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBorder1Layout.createSequentialGroup()
                        .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jSeparator2)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelBorder1Layout.createSequentialGroup()
                                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(firstName, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGap(26, 26, 26))
                    .addGroup(panelBorder1Layout.createSequentialGroup()
                        .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5)
                            .addComponent(jLabel4)
                            .addComponent(jLabel1)
                            .addGroup(panelBorder1Layout.createSequentialGroup()
                                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel6)
                                    .addComponent(roomType, javax.swing.GroupLayout.PREFERRED_SIZE, 283, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel7)
                                    .addComponent(roomNumberUpdated, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(panelBorder1Layout.createSequentialGroup()
                                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel8)
                                    .addComponent(checkIn, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel9)
                                    .addComponent(checkOut, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel10)
                                    .addComponent(numNight, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(panelBorder1Layout.createSequentialGroup()
                                .addComponent(btnSaveReserv, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnCheckin, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnCheckout, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(contactNumber, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(145, 145, 145))))
        );
        panelBorder1Layout.setVerticalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(firstName, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(contactNumber, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelBorder1Layout.createSequentialGroup()
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(roomType, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelBorder1Layout.createSequentialGroup()
                        .addComponent(jLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(roomNumberUpdated, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(26, 26, 26)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelBorder1Layout.createSequentialGroup()
                        .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8)
                            .addComponent(jLabel10))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(checkIn, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnSaveReserv, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnCheckin, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnCheckout, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(panelBorder1Layout.createSequentialGroup()
                        .addComponent(jLabel9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(checkOut, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(numNight, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        panelBorder2.setBackground(new java.awt.Color(255, 255, 255));

        lbTotal1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lbTotal1.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        lbTotal1.setText("0");

        lbRoom.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        lbRoom.setForeground(new java.awt.Color(51, 51, 51));
        lbRoom.setText("Room -");

        lbNight.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        lbNight.setForeground(new java.awt.Color(51, 51, 51));
        lbNight.setText("Nights stayed");

        lbSub.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        lbSub.setForeground(new java.awt.Color(51, 51, 51));
        lbSub.setText("Subtotal");

        lbTax.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        lbTax.setForeground(new java.awt.Color(51, 51, 51));
        lbTax.setText("Tax (12% VAT)");

        lbRoom1.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        lbRoom1.setForeground(new java.awt.Color(51, 51, 51));
        lbRoom1.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        lbRoom1.setText("0");

        lbNight1.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        lbNight1.setForeground(new java.awt.Color(51, 51, 51));
        lbNight1.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        lbNight1.setText("0");

        lbSub1.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        lbSub1.setForeground(new java.awt.Color(51, 51, 51));
        lbSub1.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        lbSub1.setText("0");

        lbTax1.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        lbTax1.setForeground(new java.awt.Color(51, 51, 51));
        lbTax1.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        lbTax1.setText("0");

        jLabel11.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel11.setText("Updated Bill");

        lbTotal.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lbTotal.setText("TOTAL");

        lbRoom2.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        lbRoom2.setForeground(new java.awt.Color(0, 204, 0));

        javax.swing.GroupLayout panelBorder2Layout = new javax.swing.GroupLayout(panelBorder2);
        panelBorder2.setLayout(panelBorder2Layout);
        panelBorder2Layout.setHorizontalGroup(
            panelBorder2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder2Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(panelBorder2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jSeparator1, javax.swing.GroupLayout.DEFAULT_SIZE, 252, Short.MAX_VALUE)
                    .addGroup(panelBorder2Layout.createSequentialGroup()
                        .addComponent(lbTotal)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lbTotal1, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelBorder2Layout.createSequentialGroup()
                        .addComponent(lbTax)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lbTax1, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelBorder2Layout.createSequentialGroup()
                        .addComponent(lbSub)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lbSub1, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelBorder2Layout.createSequentialGroup()
                        .addComponent(lbNight)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lbNight1, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelBorder2Layout.createSequentialGroup()
                        .addComponent(jLabel11)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(panelBorder2Layout.createSequentialGroup()
                        .addComponent(lbRoom)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbRoom2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(18, 18, 18)
                        .addComponent(lbRoom1, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(20, 20, 20))
        );
        panelBorder2Layout.setVerticalGroup(
            panelBorder2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBorder2Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(panelBorder2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(panelBorder2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lbRoom)
                        .addComponent(lbRoom1))
                    .addComponent(lbRoom2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(panelBorder2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbNight)
                    .addComponent(lbNight1))
                .addGap(18, 18, 18)
                .addGroup(panelBorder2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbSub)
                    .addComponent(lbSub1))
                .addGap(18, 18, 18)
                .addGroup(panelBorder2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbTax)
                    .addComponent(lbTax1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 29, Short.MAX_VALUE)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelBorder2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbTotal1, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14))
        );

        panelBorder3.setBackground(new java.awt.Color(255, 255, 255));

        jLabel12.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel12.setText("Status Timeline");

        jLabel13.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        jLabel13.setText("Check-in:");

        jLabel14.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        jLabel14.setText("Check-out:");

        in1.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        in1.setForeground(new java.awt.Color(0, 204, 0));

        out1.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        out1.setForeground(new java.awt.Color(0, 204, 0));

        javax.swing.GroupLayout panelBorder3Layout = new javax.swing.GroupLayout(panelBorder3);
        panelBorder3.setLayout(panelBorder3Layout);
        panelBorder3Layout.setHorizontalGroup(
            panelBorder3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder3Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(panelBorder3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelBorder3Layout.createSequentialGroup()
                        .addComponent(jLabel14)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(out1, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelBorder3Layout.createSequentialGroup()
                        .addComponent(jLabel13)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(in1, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel12))
                .addContainerGap(120, Short.MAX_VALUE))
        );
        panelBorder3Layout.setVerticalGroup(
            panelBorder3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(panelBorder3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(in1, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelBorder3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14)
                    .addComponent(out1, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        panelBorder4.setBackground(new java.awt.Color(255, 255, 255));

        tableView2.setBackground(new java.awt.Color(247, 247, 247));
        tableView2.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        tableView2.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        tableView2.setModel(new javax.swing.table.DefaultTableModel(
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
        tableView2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableView2MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tableView2);

        javax.swing.GroupLayout panelBorder4Layout = new javax.swing.GroupLayout(panelBorder4);
        panelBorder4.setLayout(panelBorder4Layout);
        panelBorder4Layout.setHorizontalGroup(
            panelBorder4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1)
                .addContainerGap())
        );
        panelBorder4Layout.setVerticalGroup(
            panelBorder4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 158, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panelBorder1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelBorder2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelBorder3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
            .addComponent(panelBorder4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(panelBorder2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(panelBorder3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(panelBorder1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelBorder4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void roomTypeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_roomTypeActionPerformed
		// TODO add your handling code here:
    }//GEN-LAST:event_roomTypeActionPerformed

    private void roomNumberUpdatedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_roomNumberUpdatedActionPerformed
		// TODO add your handling code here:
    }//GEN-LAST:event_roomNumberUpdatedActionPerformed

    private void btnSaveReservActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveReservActionPerformed




		if (selectedID == -1) {
			JOptionPane.showMessageDialog(null,
					"Please click a row from the table first before updating.",
					"No Row Selected", JOptionPane.WARNING_MESSAGE);
			return;
		}

		String guestName = firstName.getText().trim();
		//String guestName = lastName.getText().trim();
		String gContactNumber = contactNumber.getText().trim();
		String gRoomType = "";
		int gRoomRate = 0;
		String gcheckIn = checkIn.getText().trim();
		String gcheckOut = checkOut.getText().trim();
		String gRoomNumber = roomNumberUpdated.getSelectedItem().toString();

		int gID = 0;
		gID++;

		if (store.getOccupiedRooms().contains(gRoomNumber)) {
			JOptionPane.showMessageDialog(null,
					"Room " + gRoomNumber + " is already occupied. Please select another room.",
					"Room Unavailable",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		int gNights = 0;

		try {
			NightsStayed bk = new NightsStayed(gcheckIn, gcheckOut);
			gNights = bk.getNumberOfNights();
			
			if (gNights == 1) {
				numNight.setText(gNights + " Night");
			}
			else if (gNights > 1) {
				numNight.setText(gNights + " Nights");
			}
		} catch (IllegalArgumentException | IllegalStateException ex) {
			JOptionPane.showMessageDialog(null, ex.getMessage(), "Error",
					JOptionPane.ERROR_MESSAGE);
			return;
		}

		if (roomType.getSelectedIndex() == 0) {
			gRoomType = "Standard";
			gRoomRate = 1500;
		}
		else if (roomType.getSelectedIndex() == 1) {
			gRoomType = "Deluxe";
			gRoomRate = 2500;
		}
		else if (roomType.getSelectedIndex() == 2) {
			gRoomType = "Suite";
			gRoomRate = 4000;
		}
		
		
		in1.setText(gcheckIn);
		out1.setText(gcheckOut);

		int gSubtotal = gRoomRate * gNights;
		double gTax = gSubtotal * 0.12;
		double gFinalTotal = gSubtotal + gTax;

		store.addReservation(new Reservations.ReservationRecord(
				guestName,
				gContactNumber,
				gRoomNumber,
				gRoomType,
				gcheckIn,
				gcheckOut,
				gFinalTotal,
				StatusType.RESERVED
		));

		roomNumberUpdated.repaint();

		try {
			Connection con = db.getConnection();
			System.out.println("UPDATE Data - btnSave");

			String sql = "UPDATE guest_information SET "
					+ "guestName = ?, "
					+ "contact = ?, "
					+ "roomNumber = ?, "
					+ "roomType = ?, "
					+ "roomRate = ?, "
					+ "checkin = ?, "
					+ "checkout = ?, "
					+ "nights = ?, "
					+ "total = ? "
					+ "WHERE id = ?";

			PreparedStatement pst = con.prepareStatement(sql);
			pst.setString(1, guestName);
			pst.setString(2, gContactNumber);
			pst.setString(3, gRoomNumber);
			pst.setString(4, gRoomType);
			pst.setInt(5, gRoomRate);
			pst.setString(6, gcheckIn);
			pst.setString(7, gcheckOut);
			pst.setInt(8, gNights);
			pst.setDouble(9, gFinalTotal);
			pst.setInt(10, selectedID); 

			pst.executeUpdate();

		} catch (SQLException e) {
			JOptionPane.showMessageDialog(null, "Database Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
			return;
		}

		store.loadFromDatabase();
		loadTableData();

		//roomNumber.repaint(); // triggers renderer to update visually
		/*area1.setText("Guest Name: " + guestName
				+ "\nContact No: " + gContactNumber
				+ "\nRoom Number: " + gRoomNumber
				+ "\nRoom Type: " + gRoomType
				+ "\nRoom Rate: " + gRoomRate
				+ "\nCheck-In: " + gcheckIn
				+ "\nCheck-Out: " + gcheckOut
				+ "\nNights Stayed: " + gNights
				+ "\nSubtotal: " + gSubtotal
				+ "\nTax: " + gTax
				+ "\nTotal: " + gFinalTotal);*/
		lbRoom2.setText(String.valueOf(gRoomType));
		lbRoom1.setText("₱" + String.valueOf(gRoomRate));
		lbNight1.setText(String.valueOf(gNights));
		lbSub1.setText("₱" + String.valueOf(gSubtotal));
		lbTax1.setText("₱" + String.valueOf(gTax));
		lbTotal1.setText("₱" + String.valueOf(gFinalTotal));

		JOptionPane.showMessageDialog(null,
				"Reservation saved! Room " + gRoomNumber + " is now occupied.",
				"Success",
				JOptionPane.INFORMATION_MESSAGE);

		//Form_View.addDataRow(gID, guestName, gContactNumber, gRoomType, gRoomRate, gcheckIn, gcheckOut, gNights, gTax);

    }//GEN-LAST:event_btnSaveReservActionPerformed

    private void btnCheckinActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCheckinActionPerformed
		String guestName = firstName.getText().trim();
		if (guestName.isBlank()) {
			JOptionPane.showMessageDialog(null, "Enter the guest name to find their reservation.", "Missing Info", JOptionPane.WARNING_MESSAGE);
			return;
		}

		try {
			Connection con = db.getConnection();

			System.out.println("UPDATE Guest - btnSave");

			PreparedStatement pst = con.prepareStatement("UPDATE guest_information SET status='OCCUPIED' WHERE guestName LIKE ? AND status='RESERVED'");

			pst.setString(1, guestName);
			int rows = pst.executeUpdate();

			if (rows > 0) {
				store.loadFromDatabase(); // sync in-memory store
				JOptionPane.showMessageDialog(null, "Check-in successful! Guest is now OCCUPIED.", "Check-In", JOptionPane.INFORMATION_MESSAGE);
				loadTableData();
			}
			else {
				JOptionPane.showMessageDialog(null, "No RESERVED reservation found for: " + guestName, "Not Found", JOptionPane.WARNING_MESSAGE);
			}
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(null, "DB Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		}


    }//GEN-LAST:event_btnCheckinActionPerformed

    private void btnCheckoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCheckoutActionPerformed
		String guestName = firstName.getText().trim();
		if (guestName.isBlank()) {
			JOptionPane.showMessageDialog(null, "Enter the guest name to check out.", "Missing Info", JOptionPane.WARNING_MESSAGE);
			return;
		}

		try {
			Connection con = db.getConnection();
			System.out.println("UPDATE Data - btnCheckout");

			PreparedStatement pst = con.prepareStatement(
					"UPDATE guest_information SET status='CHECKED_OUT' WHERE guestName LIKE ? AND status='OCCUPIED'"
			);
			pst.setString(1, "%" + guestName + "%");
			int rows = pst.executeUpdate();

			if (rows > 0) {
				store.loadFromDatabase(); // sync in-memory store
				JOptionPane.showMessageDialog(null, "Check-out successful! Room is now available.", "Check-Out", JOptionPane.INFORMATION_MESSAGE);
				loadTableData();
			}
			else {
				JOptionPane.showMessageDialog(null, "No OCCUPIED reservation found for: " + guestName, "Not Found", JOptionPane.WARNING_MESSAGE);
			}
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(null, "DB Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		}
    }//GEN-LAST:event_btnCheckoutActionPerformed

    private void tableView2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableView2MouseClicked

		int selectedRow = tableView2.getSelectedRow();

		if (selectedRow != -1) {
			// Save the ID of the selected row
			selectedID = Integer.parseInt(tableView2.getValueAt(selectedRow, 0).toString());

			firstName.setText(tableView2.getValueAt(selectedRow, 1).toString());
			contactNumber.setText(tableView2.getValueAt(selectedRow, 2).toString());
			checkIn.setText(tableView2.getValueAt(selectedRow, 6).toString());
			checkOut.setText(tableView2.getValueAt(selectedRow, 7).toString());

			String roomNo = tableView2.getValueAt(selectedRow, 3).toString();
			roomNumberUpdated.setSelectedItem(roomNo);

			String roomTypeValue = tableView2.getValueAt(selectedRow, 4).toString();
			if (roomTypeValue.equals("Standard")) {
				roomType.setSelectedIndex(0);
			}
			else if (roomTypeValue.equals("Deluxe")) {
				roomType.setSelectedIndex(1);
			}
			else if (roomTypeValue.equals("Suite")) {
				roomType.setSelectedIndex(2);
			}
		}


    }//GEN-LAST:event_tableView2MouseClicked

	/*@Override
	protected void paintComponent(Graphics g) {
		
		Graphics2D g2 = (Graphics2D)g;
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2.setColor(getBackground());
		g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
		g2.fillRect(0, 0, 25, getHeight());
		g2.fillRect(getWidth() -25, getHeight() -25, getWidth(), getHeight());
		super.paintComponent(g); 
	}
	 */

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCheckin;
    private javax.swing.JButton btnCheckout;
    private javax.swing.JButton btnSaveReserv;
    private my.hotel.swing.CheckinTXTfield checkIn;
    private my.hotel.swing.CheckoutTXTfield checkOut;
    private my.hotel.swing.ContactTXTfield contactNumber;
    private my.hotel.swing.FirstNameTXTfield firstName;
    private javax.swing.JLabel in1;
    private javax.swing.JInternalFrame jInternalFrame1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JLabel lbNight;
    private javax.swing.JLabel lbNight1;
    private javax.swing.JLabel lbRoom;
    private javax.swing.JLabel lbRoom1;
    private javax.swing.JLabel lbRoom2;
    private javax.swing.JLabel lbSub;
    private javax.swing.JLabel lbSub1;
    private javax.swing.JLabel lbTax;
    private javax.swing.JLabel lbTax1;
    private javax.swing.JLabel lbTotal;
    private javax.swing.JLabel lbTotal1;
    private javax.swing.JTextField numNight;
    private javax.swing.JLabel out1;
    private my.hotel.swing.PanelBorder panelBorder1;
    private my.hotel.swing.PanelBorder panelBorder2;
    private my.hotel.swing.PanelBorder panelBorder3;
    private my.hotel.swing.PanelBorder panelBorder4;
    private javax.swing.JComboBox<String> roomNumberUpdated;
    private javax.swing.JComboBox<String> roomType;
    private javax.swing.JTable tableView2;
    // End of variables declaration//GEN-END:variables
}

class RoomNumberRenderer extends javax.swing.DefaultListCellRenderer {

	private java.util.Set<String> occupiedRooms;

	public RoomNumberRenderer(java.util.Set<String> occupiedRooms) {
		this.occupiedRooms = occupiedRooms;
	}

	@Override
	public java.awt.Component getListCellRendererComponent(
			javax.swing.JList<?> list, Object value, int index,
			boolean isSelected, boolean cellHasFocus) {

		super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);

		if (value != null && occupiedRooms.contains(value.toString())) {
			// Show "(Occupied)" label but keep it ENABLED and selectable
			setText(value.toString() + " (Occupied)");
			setForeground(java.awt.Color.RED);
			setBackground(isSelected ? new java.awt.Color(255, 200, 200) : java.awt.Color.WHITE);
			setEnabled(true); // ← keep enabled so it can still be selected for updating
		}
		else {
			setText(value.toString());
			setForeground(java.awt.Color.BLACK);
			setBackground(isSelected ? java.awt.Color.BLUE : java.awt.Color.WHITE);
			setEnabled(true);
		}

		return this;
	}
}
