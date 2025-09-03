package com.yedam;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

import org.junit.jupiter.api.Test;

public class FileTest {
	
	@Test
	public void list() {
		
		File file = new File("C:\\temp");
		String[] list = file.list();
		for(int i = 0; i < list.length; i++) {
			System.out.println(list[i]);
		}
		
	}
	
	//@Test
	public void delete() {
		
		File file = new File("C:/temp/copy.png");
		file.renameTo(new File("C:/temp/copy_copy_copy_copy.png"));
		
	}

	@Test
	public void copy_copy() throws Exception {
		FileInputStream fi = new FileInputStream(new File("C:/temp", "copy_copy_copy_copy.png"));
		FileOutputStream fo = new FileOutputStream(new File("C:/temp", "카피카피카츄우우우ㅜ우ㅜ우우ㅜ.jpeg"));
		
		int temp;
		
		while ( (temp = fi.read()) != -1) {
			fo.write(temp);
		}
		
		fi.close();
		fo.close();
	}
}
