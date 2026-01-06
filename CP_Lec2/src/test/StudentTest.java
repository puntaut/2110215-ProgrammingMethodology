package test;
import student.Student;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class StudentTest {
	@BeforeEach
	public void setUpEach() {
		
	}
	
	@Test
	void testConstructor() {
		Student s1 = new Student();
		assertEquals("No Name", s1.getName());
		
		Student s2 = new Student("Pop");
		assertEquals("Pop", s2.getName());
		assertEquals("****", s1.getCourseGrade());
		assertEquals(s2.NUM_OF_TESTS, s2.test.length);
	}

	@Test
	void testToString() {
		Student s2 = new Student("Pop");
		assertEquals("[name=Pop", s2.toString());
	}
 
}
