package org.example.hn_ks24_cntt1_phungvanvuong_003.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "rarity")
@AllArgsConstructor
@NoArgsConstructor
public class Rarity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private Double dropRate;

    @OneToMany(mappedBy = "rarity" , cascade = CascadeType.ALL)
    private List<GameItem> items;


}
