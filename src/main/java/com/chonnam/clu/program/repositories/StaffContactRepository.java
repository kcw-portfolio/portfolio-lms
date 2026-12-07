package com.chonnam.clu.program.repositories;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.program.models.CommonCode;
import com.chonnam.clu.program.models.StaffContact;
import com.chonnam.clu.program.repositories.custom.StaffContactRepositoryCustom;

public interface StaffContactRepository extends JpaRepository<StaffContact, Long>, StaffContactRepositoryCustom , CustomRepository<StaffContact, Long> {

	public StaffContact findById(String id);

//	@Query(" select s from StaffContact s where s.name=:name and s.phone=:phone and s.email=:email ")
//	public StaffContact checkStaffContactInfo(@Param("name") String name, @Param("phone") String phone, @Param("email") String email);

	@Query("select count(s) > 0 from StaffContact s where s.id =:id ")
	public Boolean existIfId(@Param("id") String id);

	public StaffContact findBySeq(Long seq);

	@Transactional
	@Modifying
	@Query(" delete StaffContact s where s.seq in :seqList ")
	public void delete(List<Long> seqList);

	@Query(" select s.email from StaffContact s where s.seq in (:seqs) ")
	public List<String> findStaffContactMails(@Param("seqs") long[] staffContactSeqs);

	@Query(" select c from CommonCode c where c.classCode = \'1\' and c.middleCode = \'0010\' and c.detailCode != \'******\' ")
	public List<CommonCode> getList1();
	
	@Query(" select c from CommonCode c where c.classCode = \'1\' and c.middleCode = \'0011\' and c.detailCode != \'******\' ")
	public List<CommonCode> getList2();

}
