package com.example.d288.entities;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_id")
    private Long id;

    @NotBlank
    @Size(min = 1, max = 255)
    @Column(name = "customer_first_name", nullable = false)
    private String firstName;

    @NotBlank
    @Size(min = 1, max = 255)
    @Column(name = "customer_last_name", nullable = false)
    private String lastName;

    @NotBlank
    @Size(min = 1, max = 255)
    @Column(name = "address", nullable = false)
    private String address;

    @NotBlank
    @Size(min = 1, max = 20)
    @JsonAlias({"postal_code"})
    @Column(name = "postal_code", nullable = false)
    private String postalCode;

    @NotBlank
    @Size(min = 1, max = 20)
    @JsonAlias({"phone_number"})
    @Column(name = "phone", nullable = false)
    private String phone;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "division_id", nullable = false)
    private Division division;

    // One customer can have many carts
    @JsonIgnore
    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL)
    private Set<Cart> carts;

    @CreationTimestamp
    @Column(name = "create_date", updatable = false)
    private LocalDateTime createDate;

    @UpdateTimestamp
    @Column(name = "last_update")
    private LocalDateTime lastUpdate;
}