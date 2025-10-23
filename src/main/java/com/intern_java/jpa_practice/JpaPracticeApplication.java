package com.intern_java.jpa_practice;

import com.intern_java.jpa_practice.model.Course;
import com.intern_java.jpa_practice.model.Student;
import com.intern_java.jpa_practice.repository.CourseRepository;
import com.intern_java.jpa_practice.repository.StudentRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;


@SpringBootApplication
public class JpaPracticeApplication implements CommandLineRunner {

	@Autowired
	private StudentRepository studentRepository;

	@Autowired
	private CourseRepository courseRepository;

	public static void main(String[] args) {
		SpringApplication.run(JpaPracticeApplication.class, args);
	}

	@Override
	@Transactional
	public void run(String... args) throws Exception {

		System.out.println("----- BẮT ĐẦU DEMO STUDENT-COURSE (CHẠY TỪ APPLICATION) -----");

		// ----- 1. CREATE -----
		System.out.println("\n----- CREATE -----");
		Course math = new Course("Đại số tuyến tính", "Toán");
		Course physics = new Course("Vật lý đại cương", "Vật lý");
		courseRepository.save(math);
		courseRepository.save(physics);

		Student studentA = new Student("Trần Văn An", "SV001");
		Student studentB = new Student("Nguyễn Thị Bình", "SV002");
		studentA.addCourse(math);
		studentA.addCourse(physics);
		studentB.addCourse(math);
		studentRepository.save(studentA);
		studentRepository.save(studentB);
		System.out.println("Đã lưu Students và Courses.");

		System.out.println("\n----- READ -----");
		System.out.println("Danh sách sinh viên:");
		studentRepository.findAll().forEach(student -> {
			System.out.println("- " + student.getName() + " học các môn:");
			student.getCourses().forEach(course -> {
				System.out.println("  -> " + course.getCourseName());
			});
		});

		System.out.println("\n----- UPDATE -----");
		Student studentB_Update = studentRepository.findById(studentB.getId()).orElse(null);

		if (studentB_Update != null) {
			System.out.println("Tên cũ của SV (ID: " + studentB_Update.getId() + "): " + studentB_Update.getName());
			studentB_Update.setName("Nguyễn Thị Bình (Đã cập nhật)");
			studentRepository.save(studentB_Update);
			System.out.println("Tên mới: " + studentB_Update.getName());
		} else {
			System.out.println("Không tìm thấy sinh viên B để cập nhật.");
		}


		System.out.println("\n----- DELETE -----");

		System.out.println("Sắp xóa sinh viên: " + studentA.getName() + " (ID: " + studentA.getId() + ")");
		studentRepository.delete(studentA);
		System.out.println("Đã xóa Student A. Kiểm tra lại CSDL:");

		Course mathCheck = courseRepository.findById(math.getId()).get();
		System.out.println("Môn Toán (ID: " + mathCheck.getId() + ") giờ còn "
				+ mathCheck.getStudents().size() + " sinh viên.");

		System.out.println("Tổng số sinh viên còn lại trong DB: " + studentRepository.count());
	}
}