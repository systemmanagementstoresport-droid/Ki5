package Entities;

import java.io.Serializable;
import java.lang.Long;
import java.util.Date;

import javax.persistence.*;
//@NamedStoredProcedureQueries({
//	@NamedStoredProcedureQuery(name = "Report.favoriteByYear",
//			procedureName = "sp_FavoriteByYear",
//			resultClasses = Report.class,	
//			parameters = 
//					@StoredProcedureParameter(name="year",type=Integer.class,mode = ParameterMode.IN)
//			)
//})
@Entity
public class Report implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	private Serializable group;
	private Long likes;
	private Date newest;
	private Date oldest;
	
	public Report() {
	}

	public Report(Serializable group, Long likes, Date newest, Date oldest) {
		this.group = group;
		this.likes = likes;
		this.newest = newest;
		this.oldest = oldest;
	}
 
	public Serializable getGroup() {
		return this.group;
	}

	public void setGroup(Serializable group) {
		this.group = group;
	}   
	public Long getLikes() {
		return this.likes;
	}

	public void setLikes(Long likes) {
		this.likes = likes;
	}   
	public Date getNewest() {
		return this.newest;
	}

	public void setNewest(Date newest) {
		this.newest = newest;
	}   
	public Date getOldest() {
		return this.oldest;
	}

	public void setOldest(Date oldest) {
		this.oldest = oldest;
	}
   
}
