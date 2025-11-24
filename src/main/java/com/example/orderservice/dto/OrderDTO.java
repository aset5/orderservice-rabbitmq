package com.example.orderservice.dto;


import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;

public class OrderDTO {
    private Long id;

    @NotNull(message = "Restaurant cannot be null")
    private String restaurant;

    @NotNull(message = "Courier cannot be null")
    private String courier;

    @NotEmpty(message = "Foods cannot be empty")
    private List<String> foods;

    @NotNull(message = "Status cannot be null")
    private String status;

    @NotNull(message = "Region cannot be null")
    private String region;

    public OrderDTO() {}

    public OrderDTO(String restaurant, String courier, List<String> foods, String status, String region) {
        this.restaurant = restaurant;
        this.courier = courier;
        this.foods = foods;
        this.status = status;
        this.region = region;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getRestaurant() { return restaurant; }
    public void setRestaurant(String restaurant) { this.restaurant = restaurant; }

    public String getCourier() { return courier; }
    public void setCourier(String courier) { this.courier = courier; }

    public List<String> getFoods() { return foods; }
    public void setFoods(List<String> foods) { this.foods = foods; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }

    @Override
    public String toString() {
        return "OrderDTO{" +
                "id=" + id +
                ", restaurant='" + restaurant + '\'' +
                ", courier='" + courier + '\'' +
                ", foods=" + foods +
                ", status='" + status + '\'' +
                ", region='" + region + '\'' +
                '}';
    }
}