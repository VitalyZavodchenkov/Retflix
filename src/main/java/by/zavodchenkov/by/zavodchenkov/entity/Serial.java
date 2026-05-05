package by.zavodchenkov.by.zavodchenkov.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Table (name="Serial")
@Entity
@Getter
@Setter
public class Serial {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private Integer ageRestriction;
    @OneToMany (mappedBy ="serial")
    private List<Episode> episodes;
    private Integer rate;
}
