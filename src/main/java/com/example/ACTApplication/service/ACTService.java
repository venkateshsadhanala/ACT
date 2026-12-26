package com.example.ACTApplication.service;

import com.example.ACTApplication.dao.ACTEntity;

public interface ACTService {

	public ACTEntity createData(ACTEntity entity);

	public ACTEntity getActEntity(int id);
	
	public <List>ACTEntity getAllData();

	public ACTEntity updataDataEntity(ACTEntity entity, int id);

	public void DeleteData(int id);
}
