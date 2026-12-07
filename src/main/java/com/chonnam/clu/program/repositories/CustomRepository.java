package com.chonnam.clu.program.repositories;

import com.chonnam.clu.utils.SearchParam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

@NoRepositoryBean
public interface CustomRepository<T, ID extends Serializable> extends JpaRepository<T, ID> {
	void refresh(T t);
	<T> T findAllWithSearchParam(Map<String, String> parameters, Class<T> tClass);
}