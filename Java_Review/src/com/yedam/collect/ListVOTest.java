package com.yedam.collect;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

public class ListVOTest {

	@Test
	public void test1() {
		
		List<EmpVO> list = new ArrayList<>();
		list.add(new EmpVO(100, "홍길동"));
		list.add(new EmpVO(101, "김유미"));
		
		list.forEach(emp -> {
			System.out.println(emp.getEName());
		});
		
	}
	
	@Test
	public void test2() {
		
		DeptVO dept = DeptVO.builder().dName("aaa").build();
		DeptVO dept1 = DeptVO.builder().deptNo(10).dName("bbb").build();
	}
	
}
