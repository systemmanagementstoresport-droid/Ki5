package Entities;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.*;


@Entity
@Table(name="favorites")
@NamedQuery(name="Favorite.findAll", query="SELECT f FROM Favorite f")
@SqlResultSetMappings({
    @SqlResultSetMapping(name = "alertMapping", columns = {
        @ColumnResult(name = "getYear")})
})
@NamedNativeQueries({
	@NamedNativeQuery(name= "GetYear.FavoriteVideos",query="Select year(f.likeDate) as 'getYear' from favorites f group by year(f.likeDate)",
			resultSetMapping = "alertMapping")
	
})
public class Favorite implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	@Column(unique=true, nullable=false)
	private long id;
	@Temporal(TemporalType.DATE)
	private Date likeDate;

	@ManyToOne
	@JoinColumn(name="userID")
	private User user;

	@ManyToOne
	@JoinColumn(name="videoID")
	private Video video;

	public Favorite() {
	}

	public long getId() {
		return this.id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public Date getLikeDate() {
		return this.likeDate;
	}

	public void setLikeDate(Date likeDate) {
		this.likeDate = likeDate;
	}

	public User getUser() {
		return this.user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Video getVideo() {
		return this.video;
	}

	public void setVideo(Video video) {
		this.video = video;
	}

}