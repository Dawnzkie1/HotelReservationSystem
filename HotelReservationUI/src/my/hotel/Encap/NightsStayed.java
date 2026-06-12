package my.hotel.Encap;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;

public class NightsStayed {

	private LocalDate checkInDate;
	private LocalDate checkOutDate;

	DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

	public NightsStayed(String checkInDate, String checkOutDate) {
		this.checkInDate = parseDate(checkInDate);
		this.checkOutDate = parseDate(checkOutDate);
	}

	private LocalDate parseDate(String dateStr) {
		try {
			return LocalDate.parse(dateStr.trim(), FORMAT);
		} catch (DateTimeParseException e) {
			throw new IllegalArgumentException(
					"Invalid date format: '" + dateStr + "'. Use yyyy-MM-dd.");
		}
	}

	public int getNumberOfNights() {
		if (checkOutDate.isBefore(checkInDate) || checkOutDate.isEqual(checkInDate)) {
			throw new IllegalStateException(
					"Check-out date must be after check-in date.");
		}
		return (int)ChronoUnit.DAYS.between(checkInDate, checkOutDate);
	}

	public String getCheckInDate() {
		return checkInDate.format(FORMAT);
	}

	public void setCheckInDate(String date) {
		this.checkInDate = parseDate(date);
	}

	public String getCheckOutDate() {
		return checkOutDate.format(FORMAT);
	}

	public void setCheckOutDate(String date) {
		this.checkOutDate = parseDate(date);
	}

}
