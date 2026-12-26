package com.example.ACTApplication.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ACTApplication.dao.ACTEntity;
import com.example.ACTApplication.repo.ACTRepo;

@Service
public class ACTServiceImpl implements ACTService {

	@Autowired
	private ACTRepo repo;

	@Override
	public ACTEntity createData(ACTEntity entity) {
		ACTEntity save = repo.save(entity);
		return save;
	}

	@Override
	public ACTEntity getAllData() {
		List<ACTEntity> all = repo.findAll();
		return (ACTEntity) all;
	}

	@Override
	public ACTEntity getActEntity(int id) {
		Optional<ACTEntity> byId = repo.findById(id);
		if (byId.isEmpty()) {
			throw new RuntimeException("Data not found");
		}
		ACTEntity actEntity = byId.get();
		return actEntity;
	}

	@Override
	public ACTEntity updataDataEntity(ACTEntity entity, int id) {
		Optional<ACTEntity> byId = repo.findById(id);

		if (byId.isPresent()) {
			ACTEntity actEntity = byId.get();

			if (entity.getName() != null && !(entity.getName().isEmpty())) {
				actEntity.setName(entity.getName());
			}
			if (entity.getAddress() != null && !(entity.getAddress().isEmpty())) {
				actEntity.setAddress(entity.getAddress());
			}
			if (entity.getEmail() != null && !(entity.getEmail().isEmpty())) {
				actEntity.setEmail(entity.getEmail());
			}
			if (entity.getStreet() != null && !(entity.getStreet().isEmpty())) {
				actEntity.setStreet(entity.getStreet());
			}
			return repo.save(actEntity);
		} else {
			throw new RuntimeException("Data not found");
		}
	}

	@Override
	public void DeleteData(int id) {
		repo.deleteById(id);

	}

}
