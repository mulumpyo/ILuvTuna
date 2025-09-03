package com.example.demo.emp.service.empl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.emp.mapper.EmpMapper;
import com.example.demo.emp.mapper.EmpVO;
import com.example.demo.emp.service.EmpService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class EmpServiceImpl
					implements EmpService {

	final EmpMapper empMapper;

	@Override
	public List<EmpVO> getEmpList(EmpVO emp) {
		
		return empMapper.selectEmp(emp);
	}

	@Override
	public EmpVO getEmpById(String empId) {
		
		return empMapper.selectEmpById(empId);
	}

	@Override
	public boolean addEmp(EmpVO emp) {
		int result = empMapper.insertEmp(emp);
		return result > 0;
	}

	@Override
	public boolean modifyEmp(EmpVO emp) {
		//
		return false;
	}

	@Override
	public boolean removeEmp(String empId) {
		//
		return false;
	}
	
	
	
}
