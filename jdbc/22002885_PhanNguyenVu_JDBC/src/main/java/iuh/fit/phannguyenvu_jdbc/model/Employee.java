package iuh.fit.phannguyenvu_jdbc.model;

import lombok.*;
import org.springframework.data.relational.core.mapping.Table;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "employees")
public class Employee {
    private int id;
    private String name;
    private String role;
}
