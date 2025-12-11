package mk.ukim.finki.wp.lab.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
public class Dish {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;          // JPA PK

    @Column(nullable = false, unique = true)
    private String dishId;    // old lab ID (string), used in forms

    private String name;
    private String cuisine;
    private Integer preparationTime;

    @ManyToOne
    @JoinColumn(name = "chef_id")
    private Chef chef;

    public Dish(String dishId, String name, String cuisine, Integer preparationTime) {
        this.dishId = dishId;
        this.name = name;
        this.cuisine = cuisine;
        this.preparationTime = preparationTime;
    }
}
