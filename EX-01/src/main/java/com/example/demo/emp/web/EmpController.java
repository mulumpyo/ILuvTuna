package com.example.demo.emp.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.common.PageDTO;
import com.example.demo.emp.mapper.EmpMapper;
import com.example.demo.emp.mapper.EmpVO;
import com.example.demo.emp.service.EmpService;

@Controller
public class EmpController {
	
	@Autowired
	EmpService empService;
	
	@GetMapping("empList")
	public String empList(Model model, EmpVO emp, PageDTO paging) {
		paging.setPageUnit(5);
		paging.setTotalRecord(empService.getEmpList(emp));
		return "empList";
	}
	
	@GetMapping("emp")
	public String empList(Model model, @RequestParam("employeeId") String employeeId) {
		model.addAttribute("emp", empMapper.selectEmpById(employeeId));
		return "emp";
	}
}
