package DAO;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;

import Entities.Report;
import Utilities.JpaUtils;

public class DAO_Report extends DAO<Report, String>{
	
	@Override
	public void insert(Report entity) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void update(Report entity) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void delete(String key) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<Report> findAll() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Report findByID(String key) {
		// TODO Auto-generated method stub
		return null;
	}

	public List<Report> getReport(){
		EntityManager em = JpaUtils.getEntityManager();
		String jqpl = "SELECT new Report(f.video.title,count(f), "
				+ "max(f.likeDate),min(f.likeDate)) "
				+ "FROM Favorite f "
				+ "GROUP BY f.video.title";
		TypedQuery<Report> query = em.createQuery(jqpl, Report.class);
		return query.getResultList();
	}
	
}
