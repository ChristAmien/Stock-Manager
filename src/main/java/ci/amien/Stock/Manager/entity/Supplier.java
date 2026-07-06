package ci.amien.Stock.Manager.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
@Table(name = "supplier")
public class Supplier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String email;
    private String phone;
    private String address;

    @Builder.Default
    private Boolean active = true;

    @PrePersist
    public void prePersist() {
        if (active == null) active = true;
    }
}
