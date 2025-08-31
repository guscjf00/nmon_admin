package com.nmon.app.job.repository;

import org.springframework.data.repository.CrudRepository;

import com.nmon.app.job.entity.KeywordSearchResult;



public interface KeywordSearchResultRepositoryCrud extends CrudRepository<KeywordSearchResult, Long>{
	
}
