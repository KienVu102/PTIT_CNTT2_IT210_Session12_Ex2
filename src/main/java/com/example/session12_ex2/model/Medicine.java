package com.example.session12_ex2.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Medicine {

    @NotBlank(message = "Tên thuốc không được để trống")
    private String name;

    @Min(value = 1, message = "Số lượng phải lớn hơn 0")
    private int quantity;
}