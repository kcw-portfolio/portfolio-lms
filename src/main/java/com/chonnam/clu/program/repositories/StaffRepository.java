package com.chonnam.clu.program.repositories;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.repositories.custom.StaffRepositoryCustom;

public interface StaffRepository extends JpaRepository<Staff, Long>, StaffRepositoryCustom, CustomRepository<Staff, Long>, JpaSpecificationExecutor<Staff> {
	
	public Staff findById(String id);
	// 직원 개별 조회
	public Staff findByName(String name);

	// 직원 개별, 다중 삭제 (삭제여부)
	@Transactional
	@Modifying
	@Query(" update Staff s set s.useClass=0 where s.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);

	@Query(" select s from Staff s where s.id=:id and s.password=:password ")
	public Staff checkLogin(@Param("id") String name, @Param("password") String password);
	
	@Query("select count(s) > 0 from Staff s where s.email =:email ")
	public Boolean existsIfEmail(@Param("email") String email);

	public Boolean existsByEmail(String email);

	public boolean existsById(String id);

	public Staff findByIdAndPasswordAndPhone(String id,String password,String phone);

}
