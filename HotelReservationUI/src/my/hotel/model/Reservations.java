package my.hotel.model;

import java.sql.*;
import java.util.*;
import my.hotel.database.MyConnection;

public class Reservations {

	private static Reservations instance;
	private List<ReservationRecord> reservations = new ArrayList<>();
	private Set<String> occupiedRooms = new HashSet<>();
	private static final int TOTAL_ROOMS = 20;

	private Reservations() {
		loadFromDatabase();
	}

	public static Reservations getInstance() {
		if (instance == null) {

			instance = new Reservations();
		}
		return instance;
	}

	public void loadFromDatabase() {

		reservations.clear();
		occupiedRooms.clear();

		try {
			Connection con = new MyConnection().getConnection();
			System.out.println("SELECT Data - LoadFromDatabase to Reservations");

			PreparedStatement pst = con.prepareStatement("SELECT * FROM guest_information ORDER BY id DESC");
			ResultSet resultSet = pst.executeQuery();

			//System.out.println(resultSet.next());
			while (resultSet.next()) {

				StatusType status;

				try {
					status = StatusType.valueOf(resultSet.getString("status").toUpperCase());
					//System.out.println(status);
				} catch (Exception e) {
					status = StatusType.RESERVED;
				}

				ReservationRecord reserve = new ReservationRecord(
						// resultSet.getInt("id"),
						resultSet.getString("guestName"),
						resultSet.getString("contact"),
						resultSet.getString("roomNumber"),
						resultSet.getString("roomType"),
						resultSet.getString("checkin"),
						resultSet.getString("checkout"),
						resultSet.getDouble("total"),
						status);

				reservations.add(reserve);
				//System.out.println("status = "+status);
				//System.out.println("ResultSet.next() = "+resultSet.next());

				if (status == StatusType.OCCUPIED || status == StatusType.RESERVED) {
					occupiedRooms.add(reserve.roomNumber);
					//System.out.println("Recent OccopiedRooms = "+occupiedRooms);

				}
			}
		} catch (SQLException e) {
			System.err.println("DB load error: " + e.getMessage());
		}
	}

	public void addReservation(ReservationRecord r) {
		reservations.add(r);
		occupiedRooms.add(r.roomNumber);
	}

	public int getReservationCount() {

		int count = 0;

		for (int i = 0; i < reservations.size(); i++) {
			ReservationRecord records = reservations.get(i);
			if (records.status == StatusType.RESERVED) {
				count = count + 1;
				//System.out.println(records.status);
			}
		}

		return count;
	}

	public List<ReservationRecord> getReservations() {
		return Collections.unmodifiableList(reservations);

	}

	public Set<String> getOccupiedRooms() {
		//System.out.println(occupiedRooms);
		return occupiedRooms;
	}

	public int getAvailableRooms() {
		int occupiedCount = occupiedRooms.size();
		int availableRooms = TOTAL_ROOMS - occupiedCount;
		return availableRooms;
	}

	public int getOccupiedCount() {
		int count = 0;

		for (int i = 0; i < reservations.size(); i++) {
			ReservationRecord records = reservations.get(i);
			if (records.status == StatusType.OCCUPIED) {
				count = count + 1;
				//System.out.println(records.status);
			}
		}

		return count;
	}

	public double getRevenueToday() {
		double total = 0;

		for (int i = 0; i < reservations.size(); i++) {
			ReservationRecord records = reservations.get(i);

			if (records.status == StatusType.CHECKED_OUT) {
				total = total + records.total;
			}
		}

		return total;
	}

	public void clearAll() {
		reservations.clear();
		occupiedRooms.clear();
	}

	public static class ReservationRecord {

		public int id;
		public String guestName;
		public String contact;
		public String roomNumber;
		public String roomType;
		public String checkIn;
		public String checkOut;
		public double total;
		public StatusType status;

		public ReservationRecord(String guestName, String contact, String roomNumber, String roomType, String checkIn, String checkOut, double total, StatusType status) {

			this.guestName = guestName;
			this.contact = contact;
			this.roomNumber = roomNumber;
			this.roomType = roomType;
			this.checkIn = checkIn;
			this.checkOut = checkOut;
			this.total = total;
			this.status = status;
		}

		public ReservationRecord(int id, String guestName, String contact, String roomNumber, String roomType, String checkIn, String checkOut, double total, StatusType status) {

			this(guestName, contact, roomNumber, roomType, checkIn, checkOut, total, status);
			this.id = id;
		}
	}

}
