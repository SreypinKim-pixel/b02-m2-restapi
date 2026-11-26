package kh.edu.istad.restapi.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "m2_customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer customerId;

    @Column(nullable = false, length = 20)
    private String phoneNumber;

    @Column(nullable = false, length = 60)
    private String email;

    private String address;

    private Boolean isDeleted;

    @OneToOne
    private User user;



}
