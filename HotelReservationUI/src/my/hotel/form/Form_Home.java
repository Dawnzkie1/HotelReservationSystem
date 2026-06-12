package my.hotel.form;

import java.awt.Color;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;
import my.hotel.model.Model_Card;
import my.hotel.model.StatusType;
import my.hotel.swing.ScrollBar;
import my.hotel.model.Reservations;
import my.hotel.model.Reservations.ReservationRecord;

public class Form_Home extends javax.swing.JPanel {

	private Reservations store = Reservations.getInstance();

	public Form_Home() {
		initComponents();
		setupScrollPane();
		refreshDashboard();

	}

	@SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel = new javax.swing.JLayeredPane();
        card1 = new my.hotel.component.Card();
        card2 = new my.hotel.component.Card();
        card3 = new my.hotel.component.Card();
        card4 = new my.hotel.component.Card();
        panelBorder1 = new my.hotel.swing.PanelBorder();
        jLabel1 = new javax.swing.JLabel();
        spTable = new javax.swing.JScrollPane();
        table = new my.hotel.swing.Table();
        jLabel2 = new javax.swing.JLabel();

        panel.setLayout(new java.awt.GridLayout(1, 0, 10, 0));

        card1.setColor1(new java.awt.Color(51, 51, 51));
        panel.add(card1);

        card2.setColor1(new java.awt.Color(51, 51, 51));
        panel.add(card2);

        card3.setColor1(new java.awt.Color(51, 51, 51));
        panel.add(card3);

        card4.setColor1(new java.awt.Color(51, 51, 51));
        panel.add(card4);

        panelBorder1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(127, 127, 127));
        jLabel1.setText("Recent Reservations");

        spTable.setBorder(null);

        table.setBackground(new java.awt.Color(249, 249, 249));
        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Guest", "Room No.", "Type", "Check - in", "Check - out", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        spTable.setViewportView(table);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(127, 127, 127));
        jLabel2.setText("Room Status");

        javax.swing.GroupLayout panelBorder1Layout = new javax.swing.GroupLayout(panelBorder1);
        panelBorder1.setLayout(panelBorder1Layout);
        panelBorder1Layout.setHorizontalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelBorder1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(589, 589, 589)
                        .addComponent(jLabel2))
                    .addComponent(spTable, javax.swing.GroupLayout.PREFERRED_SIZE, 1149, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(96, Short.MAX_VALUE))
        );
        panelBorder1Layout.setVerticalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelBorder1Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(jLabel1))
                    .addGroup(panelBorder1Layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addComponent(jLabel2)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(spTable, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(panelBorder1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panel, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(panel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(panelBorder1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

	public void refreshDashboard() {
		card1.setData(new Model_Card(
				new ImageIcon(getClass().getResource("/my/hotel/icons/hotel.png")), "AVAILABLE ROOMS",
				String.valueOf(store.getAvailableRooms()),
				"Out of 20 total rooms"
		));
		card2.setData(new Model_Card(
				new ImageIcon(getClass().getResource("/my/hotel/icons/team.png")), "RESERVED",
				String.valueOf(store.getReservationCount()),
				"Total reservations"
		));
		card3.setData(new Model_Card(
				new ImageIcon(getClass().getResource("/my/hotel/icons/occupied.png")), "OCCUPIED",
				String.valueOf(store.getOccupiedCount()),
				"Rooms currently occupied"
		));
		card4.setData(new Model_Card(
				new ImageIcon(getClass().getResource("/my/hotel/icons/profits.png")), "REVENUE",
				"₱" + 0,
				"Total revenue"
		));

		DefaultTableModel model = (DefaultTableModel) table.getModel();
		model.setRowCount(0);

		for (int i = 0; i < store.getReservations().size(); i++) {

			ReservationRecord add = store.getReservations().get(i);
			if (add.status == StatusType.RESERVED) {
			model.addRow(new Object[]{
				add.guestName,
				add.roomNumber,
				add.roomType,
				add.checkIn,
				add.checkOut,
				add.status
			});
		}
		}
	}

	private void setupScrollPane() {
		spTable.setVerticalScrollBar(new ScrollBar());
		spTable.getVerticalScrollBar().setBackground(Color.WHITE);
		spTable.getViewport().setBackground(Color.WHITE);
		JPanel p = new JPanel();
		p.setBackground(Color.WHITE);
		spTable.setCorner(JScrollPane.UPPER_RIGHT_CORNER, p);
	}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private my.hotel.component.Card card1;
    private my.hotel.component.Card card2;
    private my.hotel.component.Card card3;
    private my.hotel.component.Card card4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLayeredPane panel;
    private my.hotel.swing.PanelBorder panelBorder1;
    private javax.swing.JScrollPane spTable;
    private my.hotel.swing.Table table;
    // End of variables declaration//GEN-END:variables
}
