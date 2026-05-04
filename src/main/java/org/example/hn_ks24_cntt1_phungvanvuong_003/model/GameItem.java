package org.example.hn_ks24_cntt1_phungvanvuong_003.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "gameitem")
@AllArgsConstructor
@NoArgsConstructor
public class GameItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String itemName;
    private String gameTitle;
    private  Double marketPrice;
    private LocalDate dropDate;
    private String itemImage;
    private Boolean isTradeable;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rarity_id")
    private Rarity rarity;

    public void setItemImage(String fileName) {
    }
}
