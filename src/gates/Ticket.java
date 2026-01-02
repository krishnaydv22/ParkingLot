package gates;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Random;

import ParkingLot.ParkingSpot;
import payment.Payment;
import vehicles.Vehicle;

public class Ticket {
	private static int count = 1000;

	private int ticketNumber;
	private LocalTime entryTime;
	private LocalTime exitTime;
	private Vehicle vehicle;
	
	private Payment payment;
	private ParkingSpot parkingSpot;
	private double parkingFee;
	
	
	
	public Ticket(ParkingSpot spot, Vehicle vehicle) {
		this.ticketNumber = ++count;
		this.parkingSpot = spot;
		this.vehicle = vehicle;
		this.entryTime = LocalTime.now();
		vehicle.assignTicket(this);
        System.out.println("[+] Ticket Issued: " + ticketNumber + " for " + vehicle.getVehicleNumber());


		
		
	}
	
	public static int getCount() {
		return count;
	}

	public static void setCount(int count) {
		Ticket.count = count;
	}

	public int getTicketNumber() {
		return ticketNumber;
	}

	public void setTicketNumber(int ticketNumber) {
		this.ticketNumber = ticketNumber;
	}

	public LocalTime getEntryTime() {
		return entryTime;
	}

	public void setEntryTime(LocalTime entryTime) {
		this.entryTime = entryTime;
	}

	public LocalTime getExitTime() {
		return exitTime;
	}

	public void setExitTime(LocalTime exitTime) {
		this.exitTime = exitTime;
	}

	public Vehicle getVehicle() {
		return vehicle;
	}

	public void setVehicle(Vehicle vehicle) {
		this.vehicle = vehicle;
	}

	public Payment getPayment() {
		return payment;
	}

	public void setPayment(Payment payment) {
		this.payment = payment;
	}

	public ParkingSpot getParkingSpot() {
		return parkingSpot;
	}

	public void setParkingSpot(ParkingSpot parkingSpot) {
		this.parkingSpot = parkingSpot;
	}

	public double getParkingFee() {
		return parkingFee;
	}

	public void setParkingFee(double parkingFee) {
		this.parkingFee = parkingFee;
	}
	
	public double getParkingDuration() {
		 /*
        Correct Way:
        double hours = Duration.between(entryTime, exitTime).toHours();
        */

		return getParkingTimeInHours();
	}
	
	public int getParkingTimeInHours() {
		
		
		return new Random().nextInt(2,5);
	}

	
	
	
	
	
	

}
