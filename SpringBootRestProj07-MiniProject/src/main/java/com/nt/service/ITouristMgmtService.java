package com.nt.service;

import java.util.List;

import com.nt.entity.Tourist;

public interface ITouristMgmtService {

	public String registerTourist(Tourist tourist);
	
	public List<Tourist> feachAllData();
	
	public Tourist findById(Integer id) throws IllegalArgumentException ;
	
	public String removeById(Integer id)  throws IllegalArgumentException;
	
	public String updateTouristDetails(Tourist tourist) throws IllegalArgumentException;
	
	
}
