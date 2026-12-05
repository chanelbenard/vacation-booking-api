package com.example.d288.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.Set;
import com.fasterxml.jackson.annotation.JsonProperty;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "divisions")
public class Division {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "division_id")
    private Long id;

    @Column(name = "division", nullable = false)
    private String division;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "create_date")
    private Date create_date;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "last_update")
    private Date last_update;

    @JsonProperty("country_id")
    @Column(name = "country_id", insertable = false, updatable = false)
    private Long country_id;

    // Many divisions belong to one country
    @JsonIgnoreProperties({"divisions", "customers"})
    @ManyToOne
    @JoinColumn(name = "country_id", nullable = false)
    private Country country;

    @JsonIgnore
    @OneToMany(mappedBy = "division")
    private Set<Customer> customers;

    @JsonProperty("name")
    public String getName() {
        return this.division;
    }

    @JsonProperty("division_id")
    public Long getDivision_id() {
        return this.id;
    }

    @JsonProperty("division_name")
    public String getDivision_name() {
        return this.division;
    }

}