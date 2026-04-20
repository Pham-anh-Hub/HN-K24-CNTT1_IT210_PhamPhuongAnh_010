package org.example._hn_k24_cntt1_phamphuonganh_010.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class LaptopDTO {

    private Long id;

    @NotNull(message = "Vui lòng không để trống tên máy")
    @Size(min = 3, max = 100)
    private String modelName;

    @NotNull(message = "Vui lòng không để trống hãng máy")
//    @Pattern(regexp = "^\\+$", message = "Vui lòng không để trống hãng máy")
    private String brand;

    @NotNull(message = "Vui lòng không để trống giá tiền")
    @Min(value = 1, message ="Vui lòng nhập giá là số thực lớn hơn 0")
    private Double price;

    @NotNull(message = "Vui lòng không để trống số lượng máy")
    @Min(value = 0, message ="Vui lòng nhập giá là số nguyên hợp lệ")
    private Integer quantity;

    public LaptopDTO() {
    }

    public LaptopDTO(Long id, String modelName, String brand, Double price, Integer quantity) {
        this.id = id;
        this.modelName = modelName;
        this.brand = brand;
        this.price = price;
        this.quantity = quantity;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
