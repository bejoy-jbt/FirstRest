package com.example.firstrestservice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.sql.Date;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;


import com.example.firstrestservice.p1.Mcontroller;

@SpringBootTest
class FirstrestserviceApplicationTests {
//	@Autowired
//	@Qualifier("c1controller")
//	public Mcontroller ob;
//	@Test
//	public void testcase1() {
//		ResponseEntity<String> x = ob.f1();
//		assertEquals("Welcome to Spring REST services", x.getBody());
//	}
//	
//	@Test
//	public void testcase2() {
//		List<StudentEntity> x = ob.f2();
//		assertEquals(x.size(), 3);
//	}
//	
//	@Test
//	public void testcase3() {
//		Optional<StudentEntity> x = ob.f3(1011);
//		assertEquals(Optional.empty(), x);
//	}
//	
//	@Test
//	public void testcase31() {
//		Optional<StudentEntity> x = ob.f3(101);
//		assertEquals("Bejoy", x.get().getFirstname());
//	}
//	
//	 @Test 
//	 public void testcase4() { 
//		 ResponseEntity<StudentEntity> x = ob.f4("Bejoy"); 
//		 assertEquals(HttpStatus.OK, x.getStatusCode()); 
//	 }
//	 
//	 @Test 
//	 public void testcase41() { 
//		 ResponseEntity<StudentEntity> x = ob.f4("Lokesh"); 
//		 assertEquals(HttpStatus.NOT_FOUND, x.getStatusCode()); 
//	 }
//	 
//	 @Test 
//	 public void testcase5() { 
//		 ResponseEntity<StudentEntity> x = ob.f5("Bejoy","BJT"); 
//		 assertEquals(HttpStatus.OK, x.getStatusCode()); 
//	 }
//	 
//	 @Test 
//	 public void testcase51() { 
//		 ResponseEntity<StudentEntity> x = ob.f5("Lokesh","Khanna"); 
//		 assertEquals(HttpStatus.NOT_FOUND, x.getStatusCode()); 
//	 }
//	 
//	 @Test 
//	 public void testcase52() { 
//		 ResponseEntity<StudentEntity> x = ob.f5("Bejoy","Khanna"); 
//		 assertEquals(HttpStatus.NOT_FOUND, x.getStatusCode()); 
//	 }
//
//	 @Test 
//	 public void testcase53() { 
//		 ResponseEntity<StudentEntity> x = ob.f5("Lokesh","BJT"); 
//		 assertEquals(HttpStatus.NOT_FOUND, x.getStatusCode()); 
//	 }
//	 
//	 @Test
//	 public void testcase6() {
//		 StudentEntity stud = new StudentEntity();
//		 stud.setStudentid(104);
//		 stud.setFirstname("Shradha");
//		 stud.setLastname("Kapoor");
//		 stud.setStudentdob(Date.valueOf("2001-07-31"));
//		 ResponseEntity<String> x = ob.f6(stud);
//		 assertEquals(HttpStatus.OK, x.getStatusCode());
//	 }
//	 
//	 @Test
//	 public void testcase61() {
//		 StudentEntity stud = new StudentEntity();
//		 stud.setStudentid(101);
//		 stud.setFirstname("Shradha");
//		 stud.setLastname("Kapoor");
//		 stud.setStudentdob(Date.valueOf("2001-07-31"));
//		 ResponseEntity<String> x = ob.f6(stud);
//		 assertEquals(HttpStatus.BAD_REQUEST, x.getStatusCode());
//	 }
//	 
//	 @Test
//	 public void testcase7() {
//		 StudentEntity stud = new StudentEntity();
//		 stud.setStudentid(104);
//		 stud.setFirstname("Shraddha");
//		 stud.setLastname("Kapoor");
//		 stud.setStudentdob(Date.valueOf("2002-07-31"));
//		 ResponseEntity<String> x = ob.f7(stud);
//		 assertEquals(HttpStatus.OK, x.getStatusCode());
//	 }
//	 
//	 @Test
//	 public void testcase71() {
//		 StudentEntity stud = new StudentEntity();
//		 stud.setStudentid(110);
//		 stud.setFirstname("Shraddha");
//		 stud.setLastname("Kapoor");
//		 stud.setStudentdob(Date.valueOf("2002-07-31"));
//		 ResponseEntity<String> x = ob.f7(stud);
//		 assertEquals(HttpStatus.NOT_FOUND, x.getStatusCode());
//	 }
//	 
//	 @Test
//	 public void testcase8() {
//		 ResponseEntity<String> x = ob.f8(104);
//		 assertEquals(HttpStatus.OK, x.getStatusCode());
//	 }
//	 
//	 @Test
//	 public void testcase81() {
//		 ResponseEntity<String> x = ob.f8(109);
//		 assertEquals(HttpStatus.NOT_FOUND, x.getStatusCode());
//	 }
}
