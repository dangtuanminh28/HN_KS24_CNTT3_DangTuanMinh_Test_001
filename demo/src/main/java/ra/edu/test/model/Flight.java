package ra.edu.test.model;

import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;

public class Flight {
    @NotNull(message = "Id không được để trống!")
    private Long id;

    @NotBlank(message = "Số hiệu không được để trống!")
    @Size(min = 5, max = 20, message = "Số hiệu phải từ 5-20 ký tự")
    private String flightNumber;

    @NotBlank(message = "Điểm đến không được để trống!")
    private String destination;

    @NotBlank(message = "Thời gian không được để trống!")
    private String departureTime;

    @Min(value = 100, message = "Giá vé không được nhỏ hơn 100")
    @Max(value = 1000, message = "Giá vé không được lớn hơn 1000")
    private double ticketPrice;

    private String airLineLogo;

    public Flight() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(double ticketPrice) {
        this.ticketPrice = ticketPrice;
    }

    public String getAirLineLogo() {
        return airLineLogo;
    }

    public void setAirLineLogo(String airLineLogo) {
        this.airLineLogo = airLineLogo;
    }
}