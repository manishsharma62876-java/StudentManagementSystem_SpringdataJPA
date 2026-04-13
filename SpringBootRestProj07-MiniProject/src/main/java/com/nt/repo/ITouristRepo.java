package com.nt.repo;

import org.springframework.data.repository.CrudRepository;

import com.nt.entity.Tourist;

public interface ITouristRepo extends CrudRepository<Tourist , Integer> {

}
