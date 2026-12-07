package com.chonnam.clu.mails.repositories;

import com.chonnam.clu.mails.model.Template;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface TemplateRepository extends JpaRepository<Template, Long> {
	Template findBySeq(Long seq);
//	Page<MailTemplates> findByUI(Pageable pageable);
//	List<MailTemplates> findAllByUI(UserInfo userInfo);

	@Query(value = "SELECT * FROM template t WHERE t.id=:id ",nativeQuery = true)
	 Template getById(@Param("id") String id);




}
