package com.ubisam.exam3.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "exam_addressGroup")
public class AddressGroup {

    @Id
    @GeneratedValue
    private Long id;

    private String name;

}
