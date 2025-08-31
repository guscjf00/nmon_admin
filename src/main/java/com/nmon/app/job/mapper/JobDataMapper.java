package com.nmon.app.job.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;

import com.nmon.app.job.entity.JobPc;
import com.nmon.app.job.entity.KeywordSearchResult;
import com.nmon.app.web.entity.WebNaverKeyword;

@Mapper
public interface JobDataMapper {
	List<JobPc> findRemainJobPc();
	List<JobPc> findRemainJobPcKeyword();
	List<JobPc> findTurnOffJobPc();
	Integer countExeRJob(Map<String, Object> map);
	Integer countExeRJobKeyword(Map<String, Object> map);
	
	
	List<JobPc> selectJobPcs(Map<String, Object> map);
	Integer countJobPcs(Map<String, Object> map);
	
	List<Map<String, Object>> getPcState(Map<String, Object> map);
	
	void resetJob();
	
	List<KeywordSearchResult> findKeywordSearchResultUpdateTarget();
	
	KeywordSearchResult findKeywordSearchResult(Map<String, Object> map);
	
	
	Integer countKeywordSearchResult(Map<String, Object> map);
	List<KeywordSearchResult> listKeywordSearchResult(Map<String, Object> map);
	
	void changePassword(Map<String, Object> map);
	void resetJobResult();
}
