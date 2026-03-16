package com.ubisam.exam3.domain.api.addresses;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ubisam.exam3.domain.Address;

public interface AddressRepository extends JpaRepository<Address, Long> {

}
