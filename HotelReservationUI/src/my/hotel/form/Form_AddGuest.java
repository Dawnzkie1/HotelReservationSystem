package my.hotel.form;

//import my.hotel.Guest.RoomNumberRenderer;
//import java.awt.Graphics;
//import java.awt.Graphics2D;
//import java.awt.RenderingHints;
import javax.swing.JOptionPane;
import my.hotel.Encap.NightsStayed;
import my.hotel.model.Reservations;
import my.hotel.model.StatusType;
import my.hotel.swing.ScrollBar;
import my.hotel.database.MyConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class Form_AddGuest extends javax.swing.JPanel {

	MyConnection db = new MyConnection();
	private Reservations store = Reservations.getInstance();

	//private Set<String> occupiedRooms = new HashSet<>();
	public Form_AddGuest() {
		initComponents();
		
		jScrollPane1.setVerticalScrollBar(new ScrollBar());
		
		roomNumberGuest.setRenderer(new RoomNumberRenderer(store.getOccupiedRooms()));
		roomNumberGuest.addActionListener(e -> {
			String selected = roomNumberGuest.getSelectedItem().toString();
			if (store.getOccupiedRooms().contains(selected)) {
				for (int i = 0; i < roomNumberGuest.getItemCount(); i++) {
					if (!store.getOccupiedRooms().contains(roomNumberGuest.getItemAt(i).toString())) {
						roomNumberGuest.setSelectedIndex(i);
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
			
			for (int i = 0; i < this.roomNumberGuest.getItemCount(); i++) {
				int existing = Integer.parseInt(this.roomNumberGuest.getItemAt(i).toString());
				if (roomNum > existing) {
					insertIndex = i + 1;
				}
			}
			this.roomNumberGuest.insertItemAt(roomNumber, insertIndex);

			JOptionPane.showMessageDialog(null,
					"Room " + roomNumber + " is now available.",
					"Room Freed",
					JOptionPane.INFORMATION_MESSAGE);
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
        jLabel3 = new javax.swing.JLabel();
        lastName = new my.hotel.swing.LastNameTXTfield();
        jLabel4 = new javax.swing.JLabel();
        contactNumber = new my.hotel.swing.ContactTXTfield();
        jLabel5 = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel6 = new javax.swing.JLabel();
        roomType = new javax.swing.JComboBox<>();
        roomNumberGuest = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        checkIn = new my.hotel.swing.CheckinTXTfield();
        checkOut = new my.hotel.swing.CheckoutTXTfield();
        btnSaveReserv = new javax.swing.JButton();
        btnClearForm = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        area1 = new javax.swing.JTextArea();
        jLabel10 = new javax.swing.JLabel();
        numNight = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        firstName = new my.hotel.swing.FirstNameTXTfield();
        error3 = new javax.swing.JLabel();
        error4 = new javax.swing.JLabel();
        error5 = new javax.swing.JLabel();
        error1 = new javax.swing.JLabel();
        error2 = new javax.swing.JLabel();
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
        lbRoomNumber = new javax.swing.JLabel();
        panelBorder3 = new my.hotel.swing.PanelBorder();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();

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
        jLabel2.setText("First Name");

        jLabel3.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(135, 135, 135));
        jLabel3.setText("Last Name");

        jLabel4.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(135, 135, 135));
        jLabel4.setText("Contact Number");

        jLabel5.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel5.setText("Guest Information");

        jLabel6.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(135, 135, 135));
        jLabel6.setText("Room Type");

        roomType.setBackground(new java.awt.Color(204, 204, 255));
        roomType.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        roomType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Standard Room — ₱1,500/night", "Deluxe Room — ₱2,500/night", "Suite — ₱4,000/night" }));
        roomType.setBorder(javax.swing.BorderFactory.createCompoundBorder());
        roomType.addActionListener(this::roomTypeActionPerformed);

        roomNumberGuest.setBackground(new java.awt.Color(204, 204, 255));
        roomNumberGuest.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        roomNumberGuest.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "100", "101", "102", "103", "104", "105", "106", "107", "108", "109", "110", "111", "112", "113", "114", "115", "116", "117", "118", "119", "120" }));
        roomNumberGuest.setBorder(javax.swing.BorderFactory.createCompoundBorder());
        roomNumberGuest.addActionListener(this::roomNumberGuestActionPerformed);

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
        btnSaveReserv.setText("Save Reservation");
        btnSaveReserv.addActionListener(this::btnSaveReservActionPerformed);

        btnClearForm.setBackground(new java.awt.Color(204, 204, 255));
        btnClearForm.setText("Clear Form");
        btnClearForm.addActionListener(this::btnClearFormActionPerformed);

        area1.setColumns(20);
        area1.setRows(5);
        area1.setDisabledTextColor(new java.awt.Color(0, 0, 0));
        area1.setEnabled(false);
        jScrollPane1.setViewportView(area1);

        jLabel10.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(135, 135, 135));
        jLabel10.setText("Total nights");

        numNight.setDisabledTextColor(new java.awt.Color(0, 0, 0));
        numNight.setEnabled(false);

        jLabel12.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel12.setText("Summary");

        error3.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        error3.setForeground(java.awt.Color.red);

        error4.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        error4.setForeground(java.awt.Color.red);

        error5.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        error5.setForeground(java.awt.Color.red);

        error1.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        error1.setForeground(java.awt.Color.red);

        error2.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        error2.setForeground(java.awt.Color.red);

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
                            .addGroup(panelBorder1Layout.createSequentialGroup()
                                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(panelBorder1Layout.createSequentialGroup()
                                        .addComponent(jLabel2)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(error1, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(0, 0, Short.MAX_VALUE))
                                    .addComponent(firstName, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(panelBorder1Layout.createSequentialGroup()
                                        .addComponent(jLabel3)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(error2, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(lastName, javax.swing.GroupLayout.PREFERRED_SIZE, 335, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(26, 26, 26))
                    .addGroup(panelBorder1Layout.createSequentialGroup()
                        .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel12)
                            .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jLabel5)
                                .addComponent(contactNumber, javax.swing.GroupLayout.PREFERRED_SIZE, 336, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(panelBorder1Layout.createSequentialGroup()
                                    .addComponent(jLabel4)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(error3, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(jLabel1)
                                .addGroup(panelBorder1Layout.createSequentialGroup()
                                    .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(roomType, javax.swing.GroupLayout.PREFERRED_SIZE, 334, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel6))
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel7)
                                        .addComponent(roomNumberGuest, javax.swing.GroupLayout.PREFERRED_SIZE, 334, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addComponent(jScrollPane1)
                                .addGroup(panelBorder1Layout.createSequentialGroup()
                                    .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(checkIn, javax.swing.GroupLayout.PREFERRED_SIZE, 257, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGroup(panelBorder1Layout.createSequentialGroup()
                                            .addComponent(jLabel8)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(error4, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGap(18, 18, 18)
                                    .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(checkOut, javax.swing.GroupLayout.PREFERRED_SIZE, 257, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGroup(panelBorder1Layout.createSequentialGroup()
                                            .addComponent(jLabel9)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(error5, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGap(18, 18, 18)
                                    .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel10)
                                        .addComponent(numNight, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGroup(panelBorder1Layout.createSequentialGroup()
                                    .addComponent(btnSaveReserv, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(btnClearForm, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(0, 29, Short.MAX_VALUE))))
        );
        panelBorder1Layout.setVerticalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3)
                    .addComponent(error1)
                    .addComponent(error2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lastName, javax.swing.GroupLayout.DEFAULT_SIZE, 33, Short.MAX_VALUE)
                    .addComponent(firstName, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(error3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(contactNumber, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(jLabel7))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(roomType, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(roomNumberGuest, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(26, 26, 26)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel9)
                        .addComponent(error5))
                    .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel8)
                        .addComponent(jLabel10)
                        .addComponent(error4)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(checkIn, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(checkOut, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(numNight, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSaveReserv, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnClearForm, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 131, Short.MAX_VALUE)
                .addContainerGap())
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
        jLabel11.setText("Bill Preview");

        lbTotal.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lbTotal.setText("TOTAL");

        lbRoom2.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        lbRoom2.setForeground(new java.awt.Color(0, 204, 0));

        lbRoomNumber.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        lbRoomNumber.setForeground(new java.awt.Color(0, 204, 0));

        javax.swing.GroupLayout panelBorder2Layout = new javax.swing.GroupLayout(panelBorder2);
        panelBorder2.setLayout(panelBorder2Layout);
        panelBorder2Layout.setHorizontalGroup(
            panelBorder2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder2Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(panelBorder2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jSeparator1, javax.swing.GroupLayout.DEFAULT_SIZE, 384, Short.MAX_VALUE)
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
                        .addGroup(panelBorder2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelBorder2Layout.createSequentialGroup()
                                .addComponent(lbRoom)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lbRoomNumber, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel11))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbRoom2, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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
                    .addComponent(lbRoom2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lbRoomNumber, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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

        jLabel13.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel13.setText("Booking Rules");

        jLabel14.setFont(new java.awt.Font("SansSerif", 0, 11)); // NOI18N
        jLabel14.setText("1. Rooms marked Reserved or Occupied cannot be booked");

        jLabel15.setFont(new java.awt.Font("SansSerif", 0, 11)); // NOI18N
        jLabel15.setText("2. Check-out must be after check-in date");

        jLabel16.setFont(new java.awt.Font("SansSerif", 0, 11)); // NOI18N
        jLabel16.setText("3. Cancellation must be 24hr before check-in");

        jLabel17.setFont(new java.awt.Font("SansSerif", 0, 11)); // NOI18N
        jLabel17.setText("4. Bill auto-computed from room rate × nights");

        javax.swing.GroupLayout panelBorder3Layout = new javax.swing.GroupLayout(panelBorder3);
        panelBorder3.setLayout(panelBorder3Layout);
        panelBorder3Layout.setHorizontalGroup(
            panelBorder3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder3Layout.createSequentialGroup()
                .addGroup(panelBorder3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelBorder3Layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addComponent(jLabel13))
                    .addGroup(panelBorder3Layout.createSequentialGroup()
                        .addGap(54, 54, 54)
                        .addGroup(panelBorder3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel15)
                            .addComponent(jLabel14)
                            .addComponent(jLabel16)
                            .addComponent(jLabel17))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelBorder3Layout.setVerticalGroup(
            panelBorder3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel13)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel14)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel15)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel16)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel17)
                .addContainerGap(9, Short.MAX_VALUE))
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
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelBorder1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panelBorder2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelBorder3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void roomTypeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_roomTypeActionPerformed
		// TODO add your handling code here:
    }//GEN-LAST:event_roomTypeActionPerformed

    private void roomNumberGuestActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_roomNumberGuestActionPerformed
		// TODO add your handling code here:
    }//GEN-LAST:event_roomNumberGuestActionPerformed

    private void btnSaveReservActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveReservActionPerformed

		String guestName = firstName.getText().trim() + " " + lastName.getText().trim();
		String gContactNumber = contactNumber.getText().trim();
		String gcheckIn = checkIn.getText().trim();
		String gcheckOut = checkOut.getText().trim();
		String gRoomNumber = roomNumberGuest.getSelectedItem().toString();

		if (guestName.isBlank() || gContactNumber.isBlank() || gcheckIn.isBlank() || gcheckOut.isBlank()) {
			error1.setText("*");
			error2.setText("*");
			error3.setText("*");
			error4.setText("*");
			error5.setText("*");
			
			JOptionPane.showMessageDialog(null, "Please fill in all fields.", "Missing Info", JOptionPane.WARNING_MESSAGE);
			
			return;
		}

		if (store.getOccupiedRooms().contains(gRoomNumber)) {
			JOptionPane.showMessageDialog(null,
					"Room " + gRoomNumber + " is already occupied. Please select another room.",
					"Room Unavailable", JOptionPane.WARNING_MESSAGE);
			return;
		}

		int gNights;
		
		try {

			NightsStayed bk = new NightsStayed(gcheckIn, gcheckOut);

			gNights = bk.getNumberOfNights();

			//numNight.setText(gNights + (gNights == 1 ? " Night" : " Nights"));
		if (gNights == 1) {

				numNight.setText(gNights + " Night");
			}
			else {
				numNight.setText(gNights + " Nights");

			}

		} catch (IllegalArgumentException | IllegalStateException ex) {
			error4.setText("*");
			error5.setText("*");
			JOptionPane.showMessageDialog(null, ex.getMessage(), "Date Error", JOptionPane.ERROR_MESSAGE);
			return;
		}

		String gRoomType;
		int gRoomRate;

		switch (roomType.getSelectedIndex()) {
			case 1:
				gRoomType = "Deluxe";
				gRoomRate = 2500;
				break;
			case 2:
				gRoomType = "Suite";
				gRoomRate = 4000;
				break;
			default:
				gRoomType = "Standard";
				gRoomRate = 1500;
				break;
		}

		int gSubtotal = gRoomRate * gNights;
		double gTax = gSubtotal * 0.12;
		double gFinalTotal = gSubtotal + gTax;

		try {
			Connection con = db.getConnection();
			System.out.println("INSERT Data - Add Reservation");
			
			String sql = "INSERT INTO `guest_information`"
					+ "(`guestName`,`contact`,`roomNumber`,`roomType`,`roomRate`,`checkin`,`checkout`,`nights`,`total`,`status`)"
					+ " VALUES (?,?,?,?,?,?,?,?,?,?)";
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
			pst.setString(10, "RESERVED");
			pst.executeUpdate();
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(null, "Database Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
			return;
		}

		store.addReservation(new Reservations.ReservationRecord(
				guestName, gContactNumber, gRoomNumber, gRoomType,
				gcheckIn, gcheckOut, gFinalTotal, StatusType.RESERVED
		));
		roomNumberGuest.repaint();

		lbRoomNumber.setText(gRoomNumber);
		lbRoom2.setText(gRoomType);
		lbRoom1.setText("₱" + gRoomRate);
		lbNight1.setText(String.valueOf(gNights));
		lbSub1.setText("₱" + gSubtotal);
		lbTax1.setText("₱" + String.format("%.2f", gTax));
		lbTotal1.setText("₱" + String.format("%.2f", gFinalTotal));

		area1.setText("Guest Name: " + guestName
				+ "\nContact No: " + gContactNumber
				+ "\nRoom Number: " + gRoomNumber
				+ "\nRoom Type: " + gRoomType
				+ "\nRoom Rate: ₱" + gRoomRate
				+ "\nCheck-In: " + gcheckIn
				+ "\nCheck-Out: " + gcheckOut
				+ "\nNights Stayed: " + gNights
				+ "\nSubtotal: ₱" + gSubtotal
				+ "\nTax (12%): ₱" + String.format("%.2f", gTax)
				+ "\nTotal: ₱" + String.format("%.2f", gFinalTotal));

		JOptionPane.showMessageDialog(null,
				"Reservation saved! Room " + gRoomNumber + " is now reserved.",
				"Success", JOptionPane.INFORMATION_MESSAGE);

    }//GEN-LAST:event_btnSaveReservActionPerformed

    private void btnClearFormActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearFormActionPerformed
		firstName.setText("");
		lastName.setText("");
		contactNumber.setText("");
		checkIn.setText("");
		checkOut.setText("");
		numNight.setText("");

		lbRoom2.setText("");
		lbRoom1.setText("");
		lbNight1.setText("");
		lbSub1.setText("");
		lbTax1.setText("");
		lbTotal1.setText("");

		area1.setText("");

		//occupiedRooms.clear();
		//store.clearAll();
		roomNumberGuest.repaint();


    }//GEN-LAST:event_btnClearFormActionPerformed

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
    private javax.swing.JTextArea area1;
    private javax.swing.JButton btnClearForm;
    private javax.swing.JButton btnSaveReserv;
    private my.hotel.swing.CheckinTXTfield checkIn;
    private my.hotel.swing.CheckoutTXTfield checkOut;
    private my.hotel.swing.ContactTXTfield contactNumber;
    private javax.swing.JLabel error1;
    private javax.swing.JLabel error2;
    private javax.swing.JLabel error3;
    private javax.swing.JLabel error4;
    private javax.swing.JLabel error5;
    private my.hotel.swing.FirstNameTXTfield firstName;
    private javax.swing.JInternalFrame jInternalFrame1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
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
    private my.hotel.swing.LastNameTXTfield lastName;
    private javax.swing.JLabel lbNight;
    private javax.swing.JLabel lbNight1;
    private javax.swing.JLabel lbRoom;
    private javax.swing.JLabel lbRoom1;
    private javax.swing.JLabel lbRoom2;
    private javax.swing.JLabel lbRoomNumber;
    private javax.swing.JLabel lbSub;
    private javax.swing.JLabel lbSub1;
    private javax.swing.JLabel lbTax;
    private javax.swing.JLabel lbTax1;
    private javax.swing.JLabel lbTotal;
    private javax.swing.JLabel lbTotal1;
    private javax.swing.JTextField numNight;
    private my.hotel.swing.PanelBorder panelBorder1;
    private my.hotel.swing.PanelBorder panelBorder2;
    private my.hotel.swing.PanelBorder panelBorder3;
    private javax.swing.JComboBox<String> roomNumberGuest;
    private javax.swing.JComboBox<String> roomType;
    // End of variables declaration//GEN-END:variables
}

/*class RoomNumberRenderer extends javax.swing.DefaultListCellRenderer {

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
			setText(value.toString() + " (Occupied)");
			setForeground(java.awt.Color.RED);
			setBackground(java.awt.Color.LIGHT_GRAY);
			setEnabled(false); // grayed out look
		}
		else {
			setForeground(java.awt.Color.BLACK);
			setBackground(isSelected ? java.awt.Color.BLUE : java.awt.Color.WHITE);
			setEnabled(true);
		}

		return this;
	}
}*/
