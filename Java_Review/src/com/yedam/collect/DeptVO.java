package com.yedam.collect;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class DeptVO {
	
	private int deptNo;
	private String dName;
	private int location;
	
}
