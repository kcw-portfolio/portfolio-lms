package com.chonnam.clu.program.repositories;

import java.util.List;
import java.util.Optional;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramChange;
import com.chonnam.clu.program.repositories.custom.ProgramChangeRepositoryCustom;

public interface ProgramChangeRepository extends JpaRepository<ProgramChange, Long>, ProgramChangeRepositoryCustom, CustomRepository<ProgramChange, Long> {

	
	public ProgramChange findById(String id);
	
	public ProgramChange findByName(String name);
//	
//	//대학별 && 전공 정보
//	@Query(" select m from ProgramChange m where m.department.university.seq =:universitySeq and m.name=:name  and m.useClass=1  ")
//	public ProgramChange findByUniversityAndName(@Param("universitySeq") Long universitySeq, @Param("name") String name);
//
//
//	@Query(" select m from ProgramChange m where m.department.seq =:departmentSeq  and m.useClass=1  order by m.name ")
//	public List<ProgramChange> findByDepartment(@Param("departmentSeq") Long departmentSeq);
	
	// 전공  개별, 다중 삭제 (삭제여부)
	@Transactional
	@Modifying
	@Query(" update ProgramChange m set m.useClass=0 where m.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);


	
	@Query("SELECT pc from ProgramChange as pc where pc.program.seq=:seq and (pc.changeStatus is null or pc.changeStatus =:status) order by pc.seq desc")
	public List<ProgramChange> findProgramChangeByProgramAndStatus(@Param("seq")Long seq,@Param("status")Integer status);
	
	public List<ProgramChange> findByProgramAndChangeStatusOrChangeStatusIsNullOrderBySeqDesc(Program program,Integer changeStatus);
	
	public Optional<ProgramChange> findTop1ByOrderBySeqDesc();
	
	public ProgramChange findTopByProgramOrderBySeqDesc(Program program);
	
	
	
//	public ProgramChange findTopByPrgramAndDegreeNot(Program program,Integer degree);
	
	
	
//	@Query("SELECT CASE WHEN COALESCE(pc.degree,0)+1 ELSE pc.degree+1 END From ProgramChange as pc WHERE pc.program.seq = :#{paramProgram.seq}",nativeQuery=true)
//	public Integer findDegreeByProgram(@Param("paramProgram") Program program);
	

}
