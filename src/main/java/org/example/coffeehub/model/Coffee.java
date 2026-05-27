package org.example.coffeehub.model;

import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Coffee {
    private String uuid;
    private String name;
    private double price;
    private Boolean is_available;

}
