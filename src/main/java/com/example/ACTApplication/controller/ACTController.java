package com.example.ACTApplication.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ACTApplication.dao.ACTEntity;
import com.example.ACTApplication.service.ACTServiceImpl;

@RestController
@RequestMapping("/act")
public class ACTController {

	@Autowired
	private ACTServiceImpl impl;
	
	@PostMapping("/posting")
	public ResponseEntity <ACTEntity> createData(@RequestBody ACTEntity entity) {
		ACTEntity data = impl.createData(entity);
		return new ResponseEntity<ACTEntity>(data,HttpStatus.OK);		
	}
	
	@GetMapping("/getting{id}")
	public ResponseEntity<ACTEntity> getActEntity(@PathVariable int id){
		ACTEntity actEntity = impl.getActEntity(id);
		return new ResponseEntity<ACTEntity>(actEntity,HttpStatus.OK);
	}
	
	@GetMapping("/getall")
	public <List>ACTEntity getAllData(){
		ACTEntity allData = impl.getAllData();
		return allData;
	}
	
	@PutMapping("/putting/{id}")
	public ResponseEntity<ACTEntity> updataDataEntity(@RequestBody ACTEntity entity,@PathVariable int id){
		ACTEntity updataDataEntity = impl.updataDataEntity(entity, id);
		return new ResponseEntity<ACTEntity>(updataDataEntity,HttpStatus.OK);
	}
	
	@DeleteMapping("/delete/{id}")
	public void DeleteData(@PathVariable int id) {
		impl.DeleteData(id);
	}
}
