package az.itbrains.compitb.models;


import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "categories")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(length = 100, nullable = false)
    String name;

    @Column(length = 100, nullable = false)
    String icon;

    @Column(length = 300, nullable = false)
    String photoUrl;

    @Column(columnDefinition = "boolean default false")
    boolean deleted;

    @Column(columnDefinition = "boolean default false")
    boolean navbar;

    int index;
}
