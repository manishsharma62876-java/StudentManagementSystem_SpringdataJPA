package com.nt.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.Tourist;
import com.nt.repo.ITouristRepo;

@Service
public class TouristMgmtServiceImpl implements ITouristMgmtService {

	@Autowired
	private ITouristRepo touristRepo;

	@Override
	public String registerTourist(Tourist tourist) {
		try {
			int idVal = touristRepo.save(tourist).getId();
			return "Tourist is registered having the id value::" + idVal;
		} catch (Exception e) {
			return "Something wrong ....! Tourist is not registered ::";
		}
	}

	@Override
	public List<Tourist> feachAllData() {

		List<Tourist> list = (List<Tourist>) touristRepo.findAll();
		return list;
	}

	@Override
	public Tourist findById(Integer id) {

		return touristRepo.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Tourist not found with this id: " + id));
	}

	@Override
	public String removeById(Integer id) throws IllegalArgumentException {

		Optional<Tourist> otp = touristRepo.findById(id);
		if (otp.isPresent()) {
			touristRepo.deleteById(id);
			return id + " Tourist id find and deleted";
		} else {
			throw new IllegalArgumentException(id + " tid not found that why tourist not deleted");
		}

	}

	@Override
	public String updateTouristDetails(Tourist tourist) throws IllegalArgumentException {
		Optional<Tourist> opt = touristRepo.findById(tourist.getId());
		if (opt.isPresent()) {
			touristRepo.save(tourist);
			return tourist.getId() + "Tourist is updated...";
		} else {
			throw new IllegalArgumentException(tourist.getId() + "Tourist id not found....");
		}

	}

}
