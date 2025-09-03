package com.example.demo.emp.service;

import java.util.List;

import com.example.demo.emp.mapper.EmpVO;

public interface EmpService {

	// 목록 조회
	List<EmpVO> getEmpList(EmpVO emp);
	
	// 단건 조회
	EmpVO getEmpById(String empId);
	
	// 사원 등록
	boolean addEmp(EmpVO emp);
	
	// 사원 수정
	boolean modifyEmp(EmpVO emp);
	
	// 사원 삭제
	boolean removeEmp(String empId);
	
}
