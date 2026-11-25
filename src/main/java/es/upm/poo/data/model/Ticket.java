package es.upm.poo.data.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Ticket {

    private Long id;
    private User user;
    private Park park;
    private TicketType type;
    private BigDecimal price;
    private LocalDate purchaseDate;
    private LocalDate validDate;

    public Ticket(TicketType type, BigDecimal price, LocalDate purchaseDate, LocalDate validDate) {
        this.setType(type);
        this.setPrice(price);
        this.setPurchaseDate(purchaseDate);
        this.setValidDate(validDate);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return this.user;
    }

    public void setUser(User user) {
        if (user == null) {
            throw new IllegalArgumentException("user es obligatorio");
        }
        this.user = user;
    }

    public Park getPark() {
        return this.park;
    }

    public void setPark(Park park) {
        if (park == null) {
            throw new IllegalArgumentException("park es obligatorio");
        }
        this.park = park;
    }

    public TicketType getType() {
        return this.type;
    }

    public void setType(TicketType type) {
        if (type == null) {
            throw new IllegalArgumentException("ticketType es obligatorio");
        }
        this.type = type;
    }

    public BigDecimal getPrice() {
        return this.price;
    }

    public void setPrice(BigDecimal price) {
        if (price == null) {
            throw new IllegalArgumentException("price es obligatorio");
        }
        if (price.signum() < 0) {
            throw  new IllegalArgumentException("price no puede ser negativo");
        }
        this.price = price;
    }

    public LocalDate getPurchaseDate() {
        return this.purchaseDate;
    }

    public void setPurchaseDate(LocalDate purchaseDate) {
        if (purchaseDate == null) {
            throw new IllegalArgumentException("purchaseDate es obligatorio");
        }
        if (this.validDate != null && purchaseDate.isAfter(this.validDate)) {
            throw new IllegalArgumentException("purchaseDate no puede ser posterior a validDate: " + purchaseDate);
        }
        this.purchaseDate = purchaseDate;
    }

    public LocalDate getValidDate() {
        return this.validDate;
    }

    public void setValidDate(LocalDate validDate) {
        if (validDate == null) {
            throw new IllegalArgumentException("validDate es obligatorio");
        }
        if (validDate.isBefore(this.purchaseDate)) {
            throw new IllegalArgumentException("validDate no puede ser anterior a purchaseDate");
        }
        this.validDate = validDate;
    }

    public enum TicketType {
        STANDARD,
        FAST_PASS
    }

    @Override
    public String toString() {
        return "Ticket{id=" + this.id
                + ", userId=" + (this.user == null ? null : this.user.getId())
                + ", parkId=" + (this.park == null ? null : this.park.getId())
                + ", ticketType=" + this.type
                + ", price=" + this.price
                + ", purchaseDate=" + this.purchaseDate
                + ", validDate=" + this.validDate + '}';
    }
}
