package my.hotel.Guest;

import my.hotel.model.StatusType;
import my.hotel.model.Reservations;
import my.hotel.database.MyConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import my.hotel.Encap.NightsStayed;
import java.sql.ResultSet;
import my.hotel.component.RoomDetails;
//import my.hotel.form.RoomNumberRenderer;
import my.hotel.main.LoginForm;
import my.hotel.model.Selection;

public class Guest extends javax.swing.JFrame {

	private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Guest.class.getName());
	Selection select = Selection.getInstance();
	MyConnection db = new MyConnection();
	private Reservations store = Reservations.getInstance();
	int foundReservationId = -1;
	int id = 0;

	public Guest() {
		initComponents();

		rooms1();
	}

	private void rooms1() {
		roomNumber1.setRenderer(new RoomNumberRenderer(store.getOccupiedRooms()));
		roomNumber1.addActionListener(e -> {
			String selected = roomNumber1.getSelectedItem().toString();
			if (store.getOccupiedRooms().contains(selected)) {
				for (int i = 0; i < roomNumber1.getItemCount(); i++) {
					if (!store.getOccupiedRooms().contains(roomNumber1.getItemAt(i).toString())) {
						roomNumber1.setSelectedIndex(i);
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

			for (int i = 0; i < this.roomNumber1.getItemCount(); i++) {
				int existing = Integer.parseInt(this.roomNumber1.getItemAt(i).toString());
				if (roomNum > existing) {
					insertIndex = i + 1;
				}
			}
			this.roomNumber1.insertItemAt(roomNumber, insertIndex);

			JOptionPane.showMessageDialog(null,
					"Room " + roomNumber + " is now available.",
					"Room Freed",
					JOptionPane.INFORMATION_MESSAGE);
		}
	}

	@SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelBorder1 = new my.hotel.swing.PanelBorder();
        panelBorder2 = new my.hotel.swing.PanelBorder();
        panelBorder31 = new my.hotel.swing.PanelBorder3();
        jLabel5 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        firstName = new my.hotel.swing.FirstNameTXTfield();
        jLabel3 = new javax.swing.JLabel();
        lastName = new my.hotel.swing.LastNameTXTfield();
        jLabel4 = new javax.swing.JLabel();
        contactNumber = new my.hotel.swing.ContactTXTfield();
        jLabel1 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        roomType = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        roomNumber1 = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        checkIn = new my.hotel.swing.CheckinTXTfield();
        jLabel9 = new javax.swing.JLabel();
        checkOut = new my.hotel.swing.CheckoutTXTfield();
        jLabel10 = new javax.swing.JLabel();
        numNight = new javax.swing.JTextField();
        btnSaveReserv = new javax.swing.JButton();
        btnClearForm = new javax.swing.JButton();
        btnViewRooms = new javax.swing.JButton();
        panelBorder32 = new my.hotel.swing.PanelBorder3();
        panelBorder4 = new my.hotel.swing.PanelBorder();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        area1 = new javax.swing.JTextArea();
        jLabel12 = new javax.swing.JLabel();
        btnClose = new javax.swing.JButton();
        panelBorder3 = new my.hotel.swing.PanelBorder();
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
        jLabel32 = new javax.swing.JLabel();
        reservationID = new javax.swing.JLabel();
        panelBorder33 = new my.hotel.swing.PanelBorder3();
        panelBorder5 = new my.hotel.swing.PanelBorder();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        guestTXTfield1 = new my.hotel.swing.GuestTXTfield();
        btnFind = new javax.swing.JButton();
        jSeparator2 = new javax.swing.JSeparator();
        panelBorder34 = new my.hotel.swing.PanelBorder3();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        lbID = new javax.swing.JLabel();
        Gname = new javax.swing.JLabel();
        gRoom = new javax.swing.JLabel();
        gDates = new javax.swing.JLabel();
        gStatus = new javax.swing.JLabel();
        jBill = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        cbReason = new javax.swing.JComboBox<>();
        btnCancel = new javax.swing.JButton();
        idSearch = new my.hotel.swing.GuestIDTXTfield1();
        jLabel29 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Booking");

        jLabel5.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Book now!");

        jLabel2.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("First Name");

        jLabel3.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Last Name");

        jLabel4.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Contact Number");

        jLabel1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Room & Dates");

        jLabel6.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Room Type");

        roomType.setBackground(new java.awt.Color(204, 204, 255));
        roomType.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        roomType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Standard Room — ₱1,500/night", "Deluxe Room — ₱2,500/night", "Suite — ₱4,000/night" }));
        roomType.setBorder(javax.swing.BorderFactory.createCompoundBorder());
        roomType.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                roomTypeMouseEntered(evt);
            }
        });
        roomType.addActionListener(this::roomTypeActionPerformed);

        jLabel7.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Room Number");

        roomNumber1.setBackground(new java.awt.Color(204, 204, 255));
        roomNumber1.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        roomNumber1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "100", "101", "102", "103", "104", "105", "106", "107", "108", "109", "110", "111", "112", "113", "114", "115", "116", "117", "118", "119", "120" }));
        roomNumber1.setBorder(javax.swing.BorderFactory.createCompoundBorder());
        roomNumber1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                roomNumber1MouseClicked(evt);
            }
        });
        roomNumber1.addActionListener(this::roomNumber1ActionPerformed);

        jLabel8.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Check-in Date");

        checkIn.addActionListener(this::checkInActionPerformed);

        jLabel9.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Check-out Date");

        jLabel10.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Total nights");

        numNight.setDisabledTextColor(new java.awt.Color(0, 0, 0));
        numNight.setEnabled(false);

        btnSaveReserv.setBackground(new java.awt.Color(204, 204, 255));
        btnSaveReserv.setText("Save Reservation");
        btnSaveReserv.addActionListener(this::btnSaveReservActionPerformed);

        btnClearForm.setBackground(new java.awt.Color(204, 204, 255));
        btnClearForm.setText("Clear Form");
        btnClearForm.addActionListener(this::btnClearFormActionPerformed);

        btnViewRooms.setBackground(new java.awt.Color(204, 204, 255));
        btnViewRooms.setText("View Rooms");
        btnViewRooms.addActionListener(this::btnViewRoomsActionPerformed);

        javax.swing.GroupLayout panelBorder31Layout = new javax.swing.GroupLayout(panelBorder31);
        panelBorder31.setLayout(panelBorder31Layout);
        panelBorder31Layout.setHorizontalGroup(
            panelBorder31Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder31Layout.createSequentialGroup()
                .addGroup(panelBorder31Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelBorder31Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(panelBorder31Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBorder31Layout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addGap(243, 243, 243))
                            .addGroup(panelBorder31Layout.createSequentialGroup()
                                .addGap(22, 22, 22)
                                .addGroup(panelBorder31Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(panelBorder31Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(contactNumber, javax.swing.GroupLayout.PREFERRED_SIZE, 336, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel4))
                                    .addGroup(panelBorder31Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(jLabel2)
                                        .addComponent(firstName, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jLabel3)
                                        .addComponent(lastName, javax.swing.GroupLayout.PREFERRED_SIZE, 335, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                        .addGroup(panelBorder31Layout.createSequentialGroup()
                            .addGap(21, 21, 21)
                            .addGroup(panelBorder31Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jLabel1)
                                .addComponent(jLabel6)
                                .addComponent(jLabel7)
                                .addComponent(roomType, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(roomNumber1, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(btnViewRooms, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(panelBorder31Layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addGroup(panelBorder31Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel9)
                            .addComponent(jLabel8)
                            .addComponent(checkIn, javax.swing.GroupLayout.DEFAULT_SIZE, 206, Short.MAX_VALUE)
                            .addComponent(checkOut, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(panelBorder31Layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addGroup(panelBorder31Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel10)
                            .addComponent(numNight, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(panelBorder31Layout.createSequentialGroup()
                                .addComponent(btnSaveReserv, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnClearForm, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(18, Short.MAX_VALUE))
        );
        panelBorder31Layout.setVerticalGroup(
            panelBorder31Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder31Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(firstName, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lastName, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(contactNumber, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelBorder31Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(roomType, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnViewRooms, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(roomNumber1, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(checkIn, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(checkOut, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(numNight, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(panelBorder31Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSaveReserv, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnClearForm, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(65, 65, 65))
        );

        panelBorder4.setBackground(new java.awt.Color(255, 255, 255));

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

        jLabel28.setFont(new java.awt.Font("SansSerif", 0, 11)); // NOI18N
        jLabel28.setText("5. Please remember your Reservation ID for Cancellation.");

        jLabel31.setFont(new java.awt.Font("SansSerif", 0, 11)); // NOI18N
        jLabel31.setText("6. You can book for your family, friends, and yourself.");

        javax.swing.GroupLayout panelBorder4Layout = new javax.swing.GroupLayout(panelBorder4);
        panelBorder4.setLayout(panelBorder4Layout);
        panelBorder4Layout.setHorizontalGroup(
            panelBorder4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder4Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(panelBorder4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelBorder4Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(panelBorder4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel15)
                            .addComponent(jLabel14)
                            .addComponent(jLabel16)
                            .addComponent(jLabel17)
                            .addComponent(jLabel28)))
                    .addComponent(jLabel13))
                .addContainerGap(29, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBorder4Layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addComponent(jLabel31, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        panelBorder4Layout.setVerticalGroup(
            panelBorder4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder4Layout.createSequentialGroup()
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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel28)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel31)
                .addContainerGap(15, Short.MAX_VALUE))
        );

        area1.setColumns(20);
        area1.setRows(5);
        area1.setDisabledTextColor(new java.awt.Color(0, 0, 0));
        area1.setEnabled(false);
        jScrollPane2.setViewportView(area1);

        jLabel12.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setText("Preview");

        btnClose.setBackground(new java.awt.Color(204, 204, 255));
        btnClose.setText("Logout");
        btnClose.addActionListener(this::btnCloseActionPerformed);

        panelBorder3.setBackground(new java.awt.Color(255, 255, 255));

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

        jLabel32.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel32.setText("Reservation ID:");

        reservationID.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N

        javax.swing.GroupLayout panelBorder3Layout = new javax.swing.GroupLayout(panelBorder3);
        panelBorder3.setLayout(panelBorder3Layout);
        panelBorder3Layout.setHorizontalGroup(
            panelBorder3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder3Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(panelBorder3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jSeparator1)
                    .addGroup(panelBorder3Layout.createSequentialGroup()
                        .addComponent(lbTotal)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lbTotal1, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelBorder3Layout.createSequentialGroup()
                        .addComponent(lbTax)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lbTax1, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelBorder3Layout.createSequentialGroup()
                        .addComponent(lbSub)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lbSub1, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelBorder3Layout.createSequentialGroup()
                        .addComponent(lbNight)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lbNight1, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelBorder3Layout.createSequentialGroup()
                        .addGroup(panelBorder3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelBorder3Layout.createSequentialGroup()
                                .addComponent(lbRoom)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lbRoomNumber, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel11))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelBorder3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(panelBorder3Layout.createSequentialGroup()
                                .addComponent(lbRoom2, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lbRoom1, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(panelBorder3Layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(jLabel32)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(reservationID, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addGap(20, 20, 20))
        );
        panelBorder3Layout.setVerticalGroup(
            panelBorder3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBorder3Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(panelBorder3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel32, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(reservationID, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panelBorder3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(panelBorder3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lbRoom)
                        .addComponent(lbRoom1))
                    .addComponent(lbRoom2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lbRoomNumber, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(panelBorder3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbNight)
                    .addComponent(lbNight1))
                .addGap(18, 18, 18)
                .addGroup(panelBorder3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbSub)
                    .addComponent(lbSub1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 17, Short.MAX_VALUE)
                .addGroup(panelBorder3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbTax)
                    .addComponent(lbTax1))
                .addGap(18, 18, 18)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelBorder3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbTotal1, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14))
        );

        javax.swing.GroupLayout panelBorder32Layout = new javax.swing.GroupLayout(panelBorder32);
        panelBorder32.setLayout(panelBorder32Layout);
        panelBorder32Layout.setHorizontalGroup(
            panelBorder32Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBorder32Layout.createSequentialGroup()
                .addGroup(panelBorder32Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelBorder32Layout.createSequentialGroup()
                        .addContainerGap(26, Short.MAX_VALUE)
                        .addGroup(panelBorder32Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(panelBorder32Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jLabel12)
                                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 344, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(panelBorder32Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(panelBorder3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(panelBorder4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(panelBorder32Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnClose, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(24, 24, 24))
        );
        panelBorder32Layout.setVerticalGroup(
            panelBorder32Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder32Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(panelBorder3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(panelBorder4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnClose, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34))
        );

        panelBorder5.setBackground(new java.awt.Color(255, 255, 255));

        jLabel18.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel18.setText("Cancel / Delete Reservation");

        jLabel19.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel19.setText("Search Details");

        btnFind.setBackground(new java.awt.Color(204, 204, 255));
        btnFind.setText("Find My Reservation");
        btnFind.addActionListener(this::btnFindActionPerformed);

        panelBorder34.setForeground(new java.awt.Color(255, 51, 102));

        jLabel20.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(255, 255, 255));
        jLabel20.setText("Reservation Found  — ");

        jLabel21.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(255, 255, 255));
        jLabel21.setText("Guest:");

        jLabel22.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(255, 255, 255));
        jLabel22.setText("Room:");

        jLabel23.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(255, 255, 255));
        jLabel23.setText("Dates:");

        jLabel24.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel24.setForeground(new java.awt.Color(255, 255, 255));
        jLabel24.setText("Status:");

        jLabel25.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        jLabel25.setForeground(new java.awt.Color(255, 255, 255));
        jLabel25.setText("Total Bill:");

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

        jLabel26.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel26.setForeground(new java.awt.Color(255, 255, 255));
        jLabel26.setText("ID");

        javax.swing.GroupLayout panelBorder34Layout = new javax.swing.GroupLayout(panelBorder34);
        panelBorder34.setLayout(panelBorder34Layout);
        panelBorder34Layout.setHorizontalGroup(
            panelBorder34Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder34Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(panelBorder34Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelBorder34Layout.createSequentialGroup()
                        .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(gRoom))
                    .addGroup(panelBorder34Layout.createSequentialGroup()
                        .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(Gname))
                    .addGroup(panelBorder34Layout.createSequentialGroup()
                        .addComponent(jLabel20)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel26)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbID))
                    .addGroup(panelBorder34Layout.createSequentialGroup()
                        .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(gDates))
                    .addGroup(panelBorder34Layout.createSequentialGroup()
                        .addComponent(jLabel24, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(gStatus))
                    .addGroup(panelBorder34Layout.createSequentialGroup()
                        .addComponent(jLabel25)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jBill)))
                .addGap(21, 21, 21))
        );
        panelBorder34Layout.setVerticalGroup(
            panelBorder34Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder34Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(panelBorder34Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel20)
                    .addComponent(lbID)
                    .addComponent(jLabel26))
                .addGap(34, 34, 34)
                .addGroup(panelBorder34Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel21)
                    .addComponent(Gname))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelBorder34Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel22)
                    .addComponent(gRoom))
                .addGap(12, 12, 12)
                .addGroup(panelBorder34Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel23)
                    .addComponent(gDates))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
                .addGroup(panelBorder34Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel24)
                    .addComponent(gStatus))
                .addGap(18, 18, 18)
                .addGroup(panelBorder34Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel25)
                    .addComponent(jBill))
                .addGap(35, 35, 35))
        );

        jLabel27.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel27.setText("Reason for Cancellation");

        cbReason.setBackground(new java.awt.Color(204, 204, 255));
        cbReason.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Guest requested cancellation", "No-show", "Booking error", "Room maintenance required", "Other" }));

        btnCancel.setBackground(new java.awt.Color(204, 204, 255));
        btnCancel.setText("Confirm Cancellation");
        btnCancel.addActionListener(this::btnCancelActionPerformed);

        jLabel29.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel29.setText("and");

        jLabel30.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        jLabel30.setText("Contact customer service: Admin123@gmail.com");

        javax.swing.GroupLayout panelBorder5Layout = new javax.swing.GroupLayout(panelBorder5);
        panelBorder5.setLayout(panelBorder5Layout);
        panelBorder5Layout.setHorizontalGroup(
            panelBorder5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder5Layout.createSequentialGroup()
                .addGroup(panelBorder5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelBorder5Layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addGroup(panelBorder5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnCancel)
                            .addComponent(jLabel27)
                            .addComponent(btnFind)
                            .addComponent(jLabel19)
                            .addComponent(jLabel18)
                            .addComponent(jSeparator2)
                            .addComponent(panelBorder34, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cbReason, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(panelBorder5Layout.createSequentialGroup()
                                .addComponent(guestTXTfield1, javax.swing.GroupLayout.PREFERRED_SIZE, 212, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel29)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(idSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(panelBorder5Layout.createSequentialGroup()
                        .addGap(62, 62, 62)
                        .addComponent(jLabel30)))
                .addContainerGap(37, Short.MAX_VALUE))
        );
        panelBorder5Layout.setVerticalGroup(
            panelBorder5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder5Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel18)
                .addGap(18, 18, 18)
                .addComponent(jLabel19)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelBorder5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(guestTXTfield1, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(idSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel29))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnFind, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelBorder34, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel27)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(cbReason, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 58, Short.MAX_VALUE)
                .addComponent(jLabel30)
                .addGap(21, 21, 21))
        );

        javax.swing.GroupLayout panelBorder33Layout = new javax.swing.GroupLayout(panelBorder33);
        panelBorder33.setLayout(panelBorder33Layout);
        panelBorder33Layout.setHorizontalGroup(
            panelBorder33Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder33Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(panelBorder5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );
        panelBorder33Layout.setVerticalGroup(
            panelBorder33Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder33Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(panelBorder5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout panelBorder2Layout = new javax.swing.GroupLayout(panelBorder2);
        panelBorder2.setLayout(panelBorder2Layout);
        panelBorder2Layout.setHorizontalGroup(
            panelBorder2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBorder2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panelBorder31, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(panelBorder32, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(panelBorder33, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );
        panelBorder2Layout.setVerticalGroup(
            panelBorder2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelBorder2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(panelBorder32, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelBorder31, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 696, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panelBorder33, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(30, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout panelBorder1Layout = new javax.swing.GroupLayout(panelBorder1);
        panelBorder1.setLayout(panelBorder1Layout);
        panelBorder1Layout.setHorizontalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBorder1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(panelBorder2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        panelBorder1Layout.setVerticalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addGap(0, 1, Short.MAX_VALUE)
                .addComponent(panelBorder2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 1, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelBorder1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelBorder1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelActionPerformed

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

		} catch (SQLException e) {
			JOptionPane.showMessageDialog(null, "DB Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		}
    }//GEN-LAST:event_btnCancelActionPerformed

    private void btnFindActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFindActionPerformed
		String searchName = guestTXTfield1.getText().trim();
		String reservID = idSearch.getText().trim();
		int rID;

		if (searchName.isEmpty() || reservID.isEmpty()) {
			JOptionPane.showMessageDialog(null, "Please enter a guest name and ID to search.", "Missing Input", JOptionPane.WARNING_MESSAGE);
			return;
		}

		try {

			rID = Integer.parseInt(reservID);

			Connection con = db.getConnection();

			PreparedStatement pst = con.prepareStatement(
					"SELECT * FROM guest_information WHERE guestName LIKE ? AND status != 'CANCELLED' LIMIT 1"
			);
			pst.setString(1, "%" + searchName + "%");
			ResultSet rs = pst.executeQuery();

			if (rs.next()) {
				foundReservationId = rs.getInt("id");
				lbID.setText(String.valueOf(foundReservationId));
				Gname.setText(rs.getString("guestName"));
				gRoom.setText(rs.getString("roomNumber"));
				gDates.setText(rs.getString("checkin") + " → " + rs.getString("checkout"));
				gStatus.setText(rs.getString("status"));
				jBill.setText("₱" + String.format("%.2f", rs.getDouble("total")));
			}
			else {
				JOptionPane.showMessageDialog(null,
						"No active reservation found for: " + searchName,
						"Not Found", JOptionPane.INFORMATION_MESSAGE);
				foundReservationId = -1;
			}
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(null, "DB Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		}
    }//GEN-LAST:event_btnFindActionPerformed

    private void btnCloseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCloseActionPerformed

		LoginForm login = new LoginForm();
		JOptionPane.showMessageDialog(null,
				"Are you sure!",
				"Guest Page", JOptionPane.YES_NO_OPTION);
		login.setVisible(true);
		this.dispose();
    }//GEN-LAST:event_btnCloseActionPerformed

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
		roomNumber1.repaint();
    }//GEN-LAST:event_btnClearFormActionPerformed

    private void btnSaveReservActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveReservActionPerformed
		String guestName = firstName.getText().trim() + " " + lastName.getText().trim();
		String gContactNumber = contactNumber.getText().trim();
		String gcheckIn = checkIn.getText().trim();
		String gcheckOut = checkOut.getText().trim();
		String gRoomNumber = roomNumber1.getSelectedItem().toString();

		if (guestName.isBlank() || gContactNumber.isBlank() || gcheckIn.isBlank() || gcheckOut.isBlank()) {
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
			numNight.setText(gNights + (gNights == 1 ? " Night" : " Nights"));
		} catch (IllegalArgumentException | IllegalStateException ex) {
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

		try {
			Connection con = db.getConnection();
			PreparedStatement pst = con.prepareStatement("SELECT id FROM guest_information WHERE guestName = ?");
			pst.setString(1, guestName);

			ResultSet resultSet = pst.executeQuery();

			if (resultSet.next()) {

				id = resultSet.getInt("id");

			}

		} catch (Exception e) {
		}

		store.addReservation(new Reservations.ReservationRecord(
				guestName, gContactNumber, gRoomNumber, gRoomType,
				gcheckIn, gcheckOut, gFinalTotal, StatusType.RESERVED
		));

		// ── After saving, mark room as occupied and auto-skip to next available ──
		roomNumber1.repaint(); // refresh the renderer visually

		// Force jump to next available room so the just-booked room can't be picked again
		for (int i = 0; i < roomNumber1.getItemCount(); i++) {
			String item = roomNumber1.getItemAt(i).toString();
			if (!store.getOccupiedRooms().contains(item)) {
				roomNumber1.setSelectedIndex(i);
				break;
			}
		}
		String id1 = String.valueOf(id);
		reservationID.setText(id1);
		//System.out.println(id1);

		reservationID.setText(id1);
		lbRoomNumber.setText(gRoomNumber);
		lbRoom2.setText(gRoomType);
		lbRoom1.setText("₱" + gRoomRate);
		lbNight1.setText(String.valueOf(gNights));
		lbSub1.setText("₱" + gSubtotal);
		lbTax1.setText("₱" + String.format("%.2f", gTax));
		lbTotal1.setText("₱" + String.format("%.2f", gFinalTotal));

		area1.setText("Guest Name: " + guestName
				+ "\nReservation ID: " + id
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

    private void checkInActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkInActionPerformed
		// TODO add your handling code here:
    }//GEN-LAST:event_checkInActionPerformed

    private void roomNumber1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_roomNumber1ActionPerformed
		// TODO add your handling code here:
    }//GEN-LAST:event_roomNumber1ActionPerformed

    private void roomTypeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_roomTypeActionPerformed
		// TODO add your handling code here:
    }//GEN-LAST:event_roomTypeActionPerformed

    private void btnViewRoomsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewRoomsActionPerformed
		RoomDetails room = new RoomDetails();

		room.addWindowListener(new java.awt.event.WindowAdapter() {
			@Override
			public void windowClosed(java.awt.event.WindowEvent e) {
				int selected = select.getSelected();
				roomType.setSelectedIndex(selected);
			}
		});

		room.setVisible(true);

    }//GEN-LAST:event_btnViewRoomsActionPerformed

    private void roomTypeMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_roomTypeMouseEntered

    }//GEN-LAST:event_roomTypeMouseEntered

    private void roomNumber1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_roomNumber1MouseClicked

    }//GEN-LAST:event_roomNumber1MouseClicked

	/**
	 * @param args the command line arguments
	 */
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
		java.awt.EventQueue.invokeLater(() -> new Guest().setVisible(true));
	}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Gname;
    private javax.swing.JTextArea area1;
    private javax.swing.JButton btnCancel;
    private javax.swing.JButton btnClearForm;
    private javax.swing.JButton btnClose;
    private javax.swing.JButton btnFind;
    private javax.swing.JButton btnSaveReserv;
    private javax.swing.JButton btnViewRooms;
    private javax.swing.JComboBox<String> cbReason;
    private my.hotel.swing.CheckinTXTfield checkIn;
    private my.hotel.swing.CheckoutTXTfield checkOut;
    private my.hotel.swing.ContactTXTfield contactNumber;
    private my.hotel.swing.FirstNameTXTfield firstName;
    private javax.swing.JLabel gDates;
    private javax.swing.JLabel gRoom;
    private javax.swing.JLabel gStatus;
    private my.hotel.swing.GuestTXTfield guestTXTfield1;
    private my.hotel.swing.GuestIDTXTfield1 idSearch;
    private javax.swing.JLabel jBill;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private my.hotel.swing.LastNameTXTfield lastName;
    private javax.swing.JLabel lbID;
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
    private my.hotel.swing.PanelBorder3 panelBorder31;
    private my.hotel.swing.PanelBorder3 panelBorder32;
    private my.hotel.swing.PanelBorder3 panelBorder33;
    private my.hotel.swing.PanelBorder3 panelBorder34;
    private my.hotel.swing.PanelBorder panelBorder4;
    private my.hotel.swing.PanelBorder panelBorder5;
    private javax.swing.JLabel reservationID;
    private javax.swing.JComboBox<String> roomNumber1;
    private javax.swing.JComboBox<String> roomType;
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
			// Guest CANNOT select occupied rooms — show as greyed out
			setText(value.toString() + " (Not Available)");
			setForeground(java.awt.Color.RED);
			setBackground(java.awt.Color.LIGHT_GRAY);
			setEnabled(false); // ← disabled for guests, they cannot pick this
		}
		else {
			setText(value != null ? value.toString() : "");
			setForeground(java.awt.Color.BLACK);
			setBackground(isSelected ? new java.awt.Color(204, 204, 255) : java.awt.Color.WHITE);
			setEnabled(true);
		}

		return this;
	}
}
