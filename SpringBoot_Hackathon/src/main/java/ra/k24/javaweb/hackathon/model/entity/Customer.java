package ra.k24.javaweb.hackathon.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Entity
@Table(name = "customers")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_id")
    private Long cusId;
    @Column(name = "customer_name", length = 50)
    private String cusName;
    private Boolean gender;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date birthday;
    private String address;
    @Column(name = "email",nullable = false, unique = true, length = 100)
    private String email;
    @Column(name = "phone",nullable = false,unique = true,length = 15)
    private String phone;
}
