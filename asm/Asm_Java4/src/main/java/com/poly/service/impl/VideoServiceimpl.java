package com.poly.service.impl;

import java.util.List;

import com.poly.dao.VideoDao;
import com.poly.dao.impl.VideoDaoimpl;
import com.poly.entity.Video;
import com.poly.service.VideoService;

public class VideoServiceimpl implements VideoService {

		private VideoDao dao;
		public VideoServiceimpl() {
			dao = new VideoDaoimpl();
		}
	@Override
	public Video findById(Integer id) {
		
		return dao.findById(id);
	}

	@Override
	public Video finByHref(String href) {
		
		return dao.finByHref(href);
	}

	@Override
	public List<Video> findAll() {
		return dao.finAll();
	}

	@Override
	public List<Video> findAll(int pageNumber, int pageSize) {
		return dao.findAll(pageNumber, pageSize);
	}

	@Override
	public Video create(Video entity) {
		entity.setisActive(Boolean.TRUE);
		entity.setViews(0);
		entity.setShares(0);
		return dao.create(entity);
	}

	@Override
	public Video update(Video entity) {
		
		return dao.update(entity);
	}

	@Override
	public Video delete(String href) {
		Video entity = finByHref(href);
		entity .setisActive(Boolean.FALSE);
		return  dao.update(entity);
	}

}
