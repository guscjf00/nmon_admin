package com.nmon.app.job.repository;

import org.springframework.data.repository.CrudRepository;

import com.nmon.app.job.entity.NbNewPost;



public interface NbNewPostRepositoryCrud extends CrudRepository<NbNewPost, Long>{
	
}
