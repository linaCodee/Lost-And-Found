package wp.finki.ukim.mk.lost_and_found.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import wp.finki.ukim.mk.lost_and_found.model.enums.ItemStatus;

import java.time.LocalDate;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Item {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    @Column(length = 500)
    private String description;
    @Enumerated(EnumType.STRING)
    private ItemStatus itemStatus;

    private LocalDate date;

    @Column
    private String image;
    @ManyToOne
    private Location location;

    private String place;

    private String phoneNumber;
    @ManyToOne
    private User user;
    public Item(String title, String description, String place, String image, ItemStatus itemStatus, LocalDate date, Location location, String phoneNumber, User user) {
        this.title = title;
        this.place=place;
        this.phoneNumber=phoneNumber;
        this.description = description;
        this.itemStatus = itemStatus;
        this.date = date;
        this.user=user;
        this.location = location;
        this.image=image;

    }

    public Item(String title, String description, String place, String image, ItemStatus itemStatus, LocalDate date, Location location, String phoneNumber) {
        this.title = title;
        this.place=place;
        this.phoneNumber=phoneNumber;
        this.description = description;
        this.itemStatus = itemStatus;
        this.date = date;
        this.location = location;
        this.image=image;

    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getPlace() {
        return place;
    }

    public void setPlace(String place) {
        this.place = place;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ItemStatus getItemStatus() {
        return itemStatus;
    }

    public void setItemStatus(ItemStatus itemStatus) {
        this.itemStatus = itemStatus;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }
}
