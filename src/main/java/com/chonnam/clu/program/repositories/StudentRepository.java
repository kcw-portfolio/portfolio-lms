package com.chonnam.clu.program.repositories;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.models.Student;
import com.chonnam.clu.program.repositories.custom.StudentRepositoryCustom;

public interface StudentRepository extends JpaRepository<Student, Long>, StudentRepositoryCustom , CustomRepository<Student, Long> {

	public Student findById(String id);
	
	public Student findBySeq(long seq);
	
	// 학생 개별 조회
	public Student findByName(String name);
	
	@Query(" select s from Student s where s.name=:name and s.phone=:phone and s.email=:email ")
	public Student chekcStudentInfo( @Param("name") String name, @Param("phone") String phone, @Param("email") String email);
	

	@Query(" select s from Student s where s.id=:id and s.password=:password ")
	public Student checkLogin(@Param("id") String name, @Param("password") String password);
	
	@Query("select count(s) > 0 from Student s where s.id =:id ")
	public Boolean existsIfId(@Param("id") String id);
	
	@Query("select count(s) > 0 from Student s where s.id =:id and s.certificationStatus is not null and s.certificationStatus in (1,2,3) ")
	public Boolean checkUserCertificationById(@Param("id") String id);

	@Query(" select s.email from Student s where s.seq in (:seqs) and s.useClass != 0 ")
	public List<String> findStudentMails(@Param("seqs") long[] seqs);
	
	//학생 관리자 인증 처리
	@Transactional
	@Modifying
	@Query(" update Student s set s.certificationStatus=:certificationStatus,s.certificationStaff=:staff  where s.seq in :seqList ")
	public Integer updateCertification(@Param("seqList") List<Long> seqList, Staff staff, Integer certificationStatus );
	
	// 학생 개별, 다중 삭제 (삭제여부)
	@Transactional
	@Modifying
	@Query(" delete Student s where s.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);

	public Student findByNameAndId(String name,String email);


	@Query(" select s from Student as s where LOWER(s.name) = :name and LOWER(s.id) = :id")
	public Student getByNameAndId(@Param("name") String name,@Param("id") String id);


	public Student findByEmailAndNameAndPhone(String email,String name,String phone);
	
	
	public List<Student> findBySeqIn(List<Long> seqList);
	

}
