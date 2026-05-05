package by.zavodchenkov.by.zavodchenkov.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


@Entity
@Table (name="Episode")
@Getter
@Setter
public class Episode {
    @Column
    private Integer length;
    private Integer rate;
    @Column (unique = true)
    private String name;
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer id;
    @JoinColumn (name="serialID")
    @ManyToOne
    private Serial serial;
}
