package kh.edu.istad.restapi.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "m2_users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(length = 50, nullable = false)
    private String username;

    @Column(length = 32, nullable = false)
    private String password;
    
    @Column(nullable = false)
    private Boolean isActive;

    @OneToOne(mappedBy = "user")
    private Customer customer;

}
