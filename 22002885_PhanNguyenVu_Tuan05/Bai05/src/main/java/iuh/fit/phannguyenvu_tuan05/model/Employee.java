package iuh.fit.phannguyenvu_tuan05.model;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Employee {

    private int id;
    private String name;
    private double salary;
    private int departmentId;
}
