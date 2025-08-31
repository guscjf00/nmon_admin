package com.nmon.app.web.entity;

import java.util.Date;

import lombok.Data;

@Data
public class OnlyObjectSeoStat {
	private Integer request_count=0;
	private Integer day_success_count=0;
	private Integer seo_day_success_count=0;
}
