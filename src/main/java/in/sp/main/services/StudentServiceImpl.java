package in.sp.main.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sp.main.entities.Student;
import in.sp.main.repositories.StudentRepository;
@Service
public class StudentServiceImpl implements StudentService
{	
	@Autowired
	private StudentRepository studentRepository;//reference of student repository made
	@Override
	public boolean addStudentDetails(Student std) {
		// TODO Auto-generated method stub
		boolean status=false;
		try {
			studentRepository.save(std);
			status=true;
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			status=false;
		}
		
		return status;
	}
	@Override
	public List<Student> getAllStdDetails() {
		// TODO Auto-generated method stub
		
			return studentRepository.findAll();
		
	}
	@Override
	public Student getStdDetails(long id) {
		// TODO Auto-generated method stub
		Optional<Student> optional =studentRepository.findById(id);
		if(optional.isPresent()) {
			return optional.get();
			
		}else {
		return null;
		}
	}
	@Override
	public boolean updateStdDetails(long id, float marks) {
		// TODO Auto-generated method stub
		Student std = getStdDetails(id);
		if(std != null) {

			std.setMarks(marks);
			studentRepository.save(std);
			
			return true;
		}
		return false;
	}
	@Override
	public boolean deleteStdDetails(long id) {
		// TODO Auto-generated method stub
		boolean status=false;
		try {

			studentRepository.deleteById(id);
			status=true;
		}

		catch(Exception e) {

		e.printStackTrace();
		status=false;

		}
		return status;
	}
	
}
