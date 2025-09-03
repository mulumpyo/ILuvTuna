package com.yedam.collect;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.junit.Ignore;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


// List<String> list = new LinkedList<>();
// ArrayList와 LinkedList 차이점, 언제 사용


public class ListTest {
	
	@Test @Ignore
	public void test() {
		List<String> list = new ArrayList<>();
		
		list.add("사과");
		list.add("바나나");
		list.add("사과");
		
		assertEquals(list.size(), 3);
		
		Set<String> set = new HashSet<>(list);
		
		assertEquals(set.size(), 2);
	}
	
	@Test @Ignore
	public void test2() {
		Set<String> list = new HashSet<>();

		list.add("사과");
		list.add("바나나");
		list.add("사과");
		
		assertEquals(list.size(), 2);
	}
	
	@Test
	public void test3() {
		// 검색
		Map<Integer, String> map = new HashMap<>();
		
		map.put(100, "홍길동");
		map.put(101, "김유신");
		
		map.get(100);
		
		// 인덱싱 속도 map: 1, list: n
	}
	
}
