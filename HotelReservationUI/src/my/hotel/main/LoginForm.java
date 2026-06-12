package my.hotel.main;

import java.awt.Font;
import java.io.File;
import javax.swing.JOptionPane;
import my.hotel.Guest.Guest;
import my.hotel.database.MyConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginForm extends javax.swing.JFrame {

	private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(LoginForm.class.getName());
	MyConnection db = new MyConnection();

	public LoginForm() {
		initComponents();
		font1();
		//btnSignin.setEnabled(false);

	}

	@SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelBorder21 = new my.hotel.swing.PanelBorder2();
        panelBorder22 = new my.hotel.swing.PanelBorder2();
        ivon = new javax.swing.JLabel();
        titleLogin = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btnSignin = new javax.swing.JButton();
        btnSignup = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        txtID = new my.hotel.swing.UserTXTfield();
        txtPass = new my.hotel.swing.PassTXTfield1();
        jLabel5 = new javax.swing.JLabel();
        warning = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Hotel Reservation System");
        setResizable(false);

        ivon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/my/hotel/icons/logohotel.png"))); // NOI18N

        titleLogin.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        titleLogin.setForeground(new java.awt.Color(255, 255, 255));
        titleLogin.setText("Roomify");

        jLabel1.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("User ID:");

        jLabel2.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Password:");

        btnSignin.setBackground(new java.awt.Color(204, 204, 255));
        btnSignin.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        btnSignin.setText("Sign In");
        btnSignin.addActionListener(this::btnSigninActionPerformed);

        btnSignup.setBackground(new java.awt.Color(204, 204, 255));
        btnSignup.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        btnSignup.setText("Sign Up");
        btnSignup.addActionListener(this::btnSignupActionPerformed);

        jLabel4.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Roomify_HotelPalace@gmail.com");

        txtID.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));

        txtPass.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));

        jLabel5.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Contact us at:");

        warning.setForeground(new java.awt.Color(255, 82, 82));

        javax.swing.GroupLayout panelBorder22Layout = new javax.swing.GroupLayout(panelBorder22);
        panelBorder22.setLayout(panelBorder22Layout);
        panelBorder22Layout.setHorizontalGroup(
            panelBorder22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder22Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(panelBorder22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel1)
                    .addComponent(ivon))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(titleLogin)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(panelBorder22Layout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addGroup(panelBorder22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBorder22Layout.createSequentialGroup()
                        .addGroup(panelBorder22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtPass, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtID, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, 228, Short.MAX_VALUE)
                            .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, 228, Short.MAX_VALUE))
                        .addGap(41, 41, 41))
                    .addGroup(panelBorder22Layout.createSequentialGroup()
                        .addGroup(panelBorder22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(panelBorder22Layout.createSequentialGroup()
                                .addComponent(btnSignin, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnSignup, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel2)
                            .addComponent(warning, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        panelBorder22Layout.setVerticalGroup(
            panelBorder22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder22Layout.createSequentialGroup()
                .addGroup(panelBorder22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelBorder22Layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(ivon))
                    .addGroup(panelBorder22Layout.createSequentialGroup()
                        .addGap(43, 43, 43)
                        .addComponent(titleLogin)))
                .addGap(45, 45, 45)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtID, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtPass, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(9, 9, 9)
                .addComponent(warning, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelBorder22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnSignup, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSignin, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4)
                .addGap(18, 18, 18))
        );

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/my/hotel/icons/New Project (2).png"))); // NOI18N

        javax.swing.GroupLayout panelBorder21Layout = new javax.swing.GroupLayout(panelBorder21);
        panelBorder21.setLayout(panelBorder21Layout);
        panelBorder21Layout.setHorizontalGroup(
            panelBorder21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder21Layout.createSequentialGroup()
                .addComponent(panelBorder22, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel3))
        );
        panelBorder21Layout.setVerticalGroup(
            panelBorder21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelBorder22, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelBorder21, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelBorder21, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

	public void font1() {
		try {
			File fontStyle = new File("src/my/hotel/fonts/SacrificeDemo-8Ox1B.ttf");
			Font font = Font.createFont(Font.TRUETYPE_FONT, fontStyle).deriveFont(32f);
			titleLogin.setFont(font);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

    private void btnSigninActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSigninActionPerformed
		String userID = txtID.getText().trim();
		String pass = String.valueOf(txtPass.getPassword()).trim();

		try {

			Connection con = db.getConnection();
			String sql = "SELECT * FROM `accounts` WHERE dbUser = ? AND dbPassowrd = ?";
			PreparedStatement pst = con.prepareStatement(sql);

			pst.setString(1, userID);
			pst.setString(2, pass);

			ResultSet set = pst.executeQuery();

			if (set.next()) {
				JOptionPane.showMessageDialog(this, "Login successful!");
				Guest guest = new Guest();
				guest.setVisible(true);
				
				//MainDashboard md = new MainDashboard();
				//md.setVisible(true);
				this.dispose();
			}

		} catch (SQLException e) {

			JOptionPane.showMessageDialog(null, e.getMessage());
		}

		if (userID.equals("admin")) {
			if (pass.equals("12345")) {
				MainDashboard md = new MainDashboard();
				md.setVisible(true);

				JOptionPane.showMessageDialog(null,
						"Welcome, " + userID + "!", "Main Dashboard", JOptionPane.PLAIN_MESSAGE);

				this.dispose();
			}

		}

		if (!userID.equals("admin") && !pass.equals("12345")) {

			warning.setText("Incorrect username and password!");

		}

		if (userID.isEmpty() || pass.isEmpty()) {
			JOptionPane.showMessageDialog(null,
					"Please enter your username and password.",
					"Missing Info", JOptionPane.WARNING_MESSAGE);
			return;
		}


    }//GEN-LAST:event_btnSigninActionPerformed

    private void btnSignupActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSignupActionPerformed
		RegisterForm rf = new RegisterForm();

		rf.setVisible(true);
		this.dispose();

    }//GEN-LAST:event_btnSignupActionPerformed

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
		java.awt.EventQueue.invokeLater(() -> new LoginForm().setVisible(true));
	}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnSignin;
    private javax.swing.JButton btnSignup;
    private javax.swing.JLabel ivon;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private my.hotel.swing.PanelBorder2 panelBorder21;
    private my.hotel.swing.PanelBorder2 panelBorder22;
    private javax.swing.JLabel titleLogin;
    private my.hotel.swing.UserTXTfield txtID;
    private my.hotel.swing.PassTXTfield1 txtPass;
    private javax.swing.JLabel warning;
    // End of variables declaration//GEN-END:variables
}
