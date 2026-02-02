package org.example.cafeapi.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString
@Builder
@Entity
@Table(name="menu")
public class MenuItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String description ;

    @Column(nullable = false)
    private Double price;


    @ElementCollection
    @CollectionTable(name="size_available",
    joinColumns = @JoinColumn(name = "item_id"))
    @Column(name="size_available",nullable = false)
    private List<String> sizeAvailable;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false ,name="drink_type")
    private DType drinkType;

    private int calories;

}
